package yetanothercandidate.superpupercrowler.analysisworker.service.utils;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;
import yetanothercandidate.superpupercrowler.analysisworker.service.HtmlReaderService;

@Slf4j
@Component
public class AnalysisWorkerUtils {

    private final AnalysisReportService analysisReportService;
    private final HtmlReaderService htmlReaderService;

    @Autowired
    public AnalysisWorkerUtils(AnalysisReportService analysisReportService, HtmlReaderService htmlReaderService) {
        this.analysisReportService = analysisReportService;
        this.htmlReaderService = htmlReaderService;
    }

    public Document retriveContent(String url) throws ProcessingAborted {
        try {
            return htmlReaderService.readDocument(url);
        } catch (Exception e) {
            String msg = "Cant download content for the "+url+" url.";
            throw new ProcessingAborted(msg, e);
        }
    }

    public void sendBasicAnalysisReport(BasicAnalysisReportDTO dto) {
        analysisReportService.basicAnalysisReportQueue().send(MessageBuilder.withPayload(dto).build());
    }

    public void sendLoginFormAnalysisReport(LoginFormAnalysisReportDTO dto) {
        analysisReportService.loginFormAnalysisReportQueue().send(MessageBuilder.withPayload(dto).build());
    }
}
