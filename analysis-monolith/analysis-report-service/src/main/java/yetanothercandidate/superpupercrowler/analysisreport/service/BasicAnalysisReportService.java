package yetanothercandidate.superpupercrowler.analysisreport.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import yetanothercandidate.superpupercrowler.analysisreport.domain.dao.BasicAnalysisReportDAO;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.BasicAnalysisReport;
import yetanothercandidate.superpupercrowler.analysisreport.domain.model.Heading;
import yetanothercandidate.superpupercrowler.analysisreport.error.NotFound;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.HeadingDTO;

import java.util.stream.Collectors;

@Slf4j
@Service
public class BasicAnalysisReportService {

    private final BasicAnalysisReportDAO reportDAO;

    @Autowired
    public BasicAnalysisReportService(BasicAnalysisReportDAO reportDAO) {
        this.reportDAO = reportDAO;
    }

    public void processBasicAnalysis(BasicAnalysisReportDTO reportDTO) {
        BasicAnalysisReport report = toDomain(reportDTO);
        BasicAnalysisReport persistedReport = reportDAO.save(report);
        log.info("request:{}; analysisUUID:{}; basic analysis report persisted successfully: {}.",
                reportDTO.getRequestId(), reportDTO.getAnalysisLeadUUID(), persistedReport);
    }

    public yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO getByAnalysisLeadUUID(String analysisLeadUUID) {
        log.info("Searching basic analysis report by uuid: {}", analysisLeadUUID);
        return reportDAO.findByAnalysisLeadUUID(analysisLeadUUID)
            .map(this::toClientDTO)
            .orElseThrow(NotFound::new);
    }

    private yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO toClientDTO(BasicAnalysisReport report) {
        yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO.BasicAnalysisReportDTOBuilder builder =
                yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO.builder()
                .analysisLeadUUID(report.getAnalysisLeadUUID())
                .isSuccessful(report.getIsSuccessful())
                .errorMessage(report.getErrorMessage())
                .title(report.getTitle())
                .url(report.getUrl())
                .htmlDocumentVersion(report.getHtmlDocumentVersion())
                .amountOfInternalLinks(report.getAmountOfInternalLinks())
                .amountOfExternalLinks(report.getAmountOfExternalLinks());

        if (report.getHeadingsInfo() != null) {
            builder.headingsInfo(report.getHeadingsInfo().stream().map(this::toHeadingDTO).collect(Collectors.toList()));
        }

        return builder.build();
    }

    private yetanothercandidate.superpupercrowler.analysisreport.client.dto.HeadingDTO toHeadingDTO(Heading heading) {
        return yetanothercandidate.superpupercrowler.analysisreport.client.dto.HeadingDTO.builder()
                .level(heading.getLevel())
                .amount(heading.getAmount())
                .build();
    }

    private BasicAnalysisReport toDomain(BasicAnalysisReportDTO reportDTO) {
        BasicAnalysisReport.BasicAnalysisReportBuilder builder = BasicAnalysisReport.builder()
                .analysisLeadUUID(reportDTO.getAnalysisLeadUUID())
                .isSuccessful(reportDTO.getIsSuccessful())
                .errorMessage(reportDTO.getError())
                .title(reportDTO.getTitle())
                .url(reportDTO.getUrl())
                .amountOfExternalLinks(reportDTO.getAmountOfExternalLinks())
                .amountOfInternalLinks(reportDTO.getAmountOfInternalLinks())
                .htmlDocumentVersion(reportDTO.getHtmlDocumentVersion());

        if (reportDTO.getHeadings() != null) {
            builder.headingsInfo(reportDTO.getHeadings().stream().map(this::toDomain).collect(Collectors.toList()));
        }

        return builder.build();
    }

    private Heading toDomain(HeadingDTO headingDTO) {
        return Heading.builder()
                .level(headingDTO.getLevel())
                .amount(headingDTO.getAmount())
                .build();
    }
}
