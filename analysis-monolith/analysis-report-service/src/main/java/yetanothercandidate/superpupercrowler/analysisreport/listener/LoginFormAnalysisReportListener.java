package yetanothercandidate.superpupercrowler.analysisreport.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.service.LoginFormAnalysisReportService;

@Slf4j
@Component
public class LoginFormAnalysisReportListener {

    private final LoginFormAnalysisReportService service;

    @Autowired
    public LoginFormAnalysisReportListener(LoginFormAnalysisReportService service) {
        this.service = service;
    }

    @StreamListener(AnalysisReportService.loginFormAnalysisReportQueue)
    public void handle(@Payload LoginFormAnalysisReportDTO reportDTO) {
        long start = System.currentTimeMillis();
        log.info("Received message: {}", reportDTO);
        service.processLoginFormAnalysisReport(reportDTO);
        long duration = System.currentTimeMillis() - start;
        log.info("request:{}; analysisUUID:{}; login form report message successfully processed in {}ms",
                reportDTO.getRequestId(), reportDTO.getAnalysisLeadUUID(), duration);
    }
}
