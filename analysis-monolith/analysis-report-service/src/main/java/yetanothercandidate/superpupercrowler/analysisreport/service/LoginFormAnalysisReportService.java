package yetanothercandidate.superpupercrowler.analysisreport.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import yetanothercandidate.superpupercrowler.analysisreport.domain.dao.LoginFormAnalysisReportDAO;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.LoginFormAnalysisReport;
import yetanothercandidate.superpupercrowler.analysisreport.error.NotFound;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;

@Slf4j
@Service
public class LoginFormAnalysisReportService {

    private final LoginFormAnalysisReportDAO reportDAO;

    @Autowired
    public LoginFormAnalysisReportService(LoginFormAnalysisReportDAO reportDAO) {
        this.reportDAO = reportDAO;
    }

    public void processLoginFormAnalysisReport(LoginFormAnalysisReportDTO reportDTO) {
        LoginFormAnalysisReport report = toDomain(reportDTO);
        LoginFormAnalysisReport persistedReport = reportDAO.save(report);
        log.info("request:{}; analysisUUID:{}; login form analysis report persisted successfully: {}.",
                reportDTO.getRequestId(), reportDTO.getAnalysisLeadUUID(), persistedReport);
    }

    public yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO getByAnalysisLeadUUID(String analysisLeadUUID) {
        log.info("Searching login form analysis report by uuid: {}", analysisLeadUUID);
        return reportDAO.findByAnalysisLeadUUID(analysisLeadUUID)
            .map(this::toClientDTO)
            .orElseThrow(NotFound::new);
    }

    private yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO toClientDTO(LoginFormAnalysisReport report) {
        return yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO.builder()
                .analysisLeadUUID(report.getAnalysisLeadUUID())
                .isSuccessful(report.getIsSuccessful())
                .url(report.getUrl())
                .errorMessage(report.getErrorMessage())
                .hasLoginForm(report.getHasLoginForm())
                .build();
    }

    private LoginFormAnalysisReport toDomain(LoginFormAnalysisReportDTO reportDTO) {
        return LoginFormAnalysisReport.builder()
                .analysisLeadUUID(reportDTO.getAnalysisLeadUUID())
                .isSuccessful(reportDTO.getIsSuccessful())
                .url(reportDTO.getUrl())
                .errorMessage(reportDTO.getErrorMessage())
                .hasLoginForm(reportDTO.getHasLoginForm())
                .build();
    }
}
