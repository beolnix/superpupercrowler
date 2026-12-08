package yetanothercandidate.superpupercrowler.analysisworker.service.utils;

import lombok.extern.slf4j.Slf4j;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.Constants;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;
import yetanothercandidate.superpupercrowler.analysisworker.service.HtmlReaderService;

@Slf4j
@Component
public class AnalysisWorkerUtils {

    private final StreamBridge streamBridge;
    private final HtmlReaderService htmlReaderService;

    @Autowired
    public AnalysisWorkerUtils(StreamBridge streamBridge, HtmlReaderService htmlReaderService) {
        this.streamBridge = streamBridge;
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
        streamBridge.send(Constants.BASIC_ANALYSIS_REPORT_QUEUE, dto);
    }

    public void sendLoginFormAnalysisReport(LoginFormAnalysisReportDTO dto) {
        streamBridge.send(Constants.LOGIN_FORM_ANALYSIS_REPORT_QUEUE, dto);
    }
}
