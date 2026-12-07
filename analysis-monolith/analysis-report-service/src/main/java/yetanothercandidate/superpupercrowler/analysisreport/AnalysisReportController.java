package yetanothercandidate.superpupercrowler.analysisreport;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import yetanothercandidate.superpupercrowler.analysisreport.client.AnalysisReportApi;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.service.BasicAnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.service.LoginFormAnalysisReportService;

@RestController
public class AnalysisReportController implements AnalysisReportApi {

    private final BasicAnalysisReportService basicReportService;
    private final LoginFormAnalysisReportService loginFormReportService;

    @Autowired
    public AnalysisReportController(BasicAnalysisReportService basicReportService, LoginFormAnalysisReportService loginFormReportService) {
        this.basicReportService = basicReportService;
        this.loginFormReportService = loginFormReportService;
    }

    @Override
    public BasicAnalysisReportDTO getBasicAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID) {
        return basicReportService.getByAnalysisLeadUUID(analysisLeadUUID);
    }

    @Override
    public LoginFormAnalysisReportDTO getLoginFormAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID) {
        return loginFormReportService.getByAnalysisLeadUUID(analysisLeadUUID);
    }
}
