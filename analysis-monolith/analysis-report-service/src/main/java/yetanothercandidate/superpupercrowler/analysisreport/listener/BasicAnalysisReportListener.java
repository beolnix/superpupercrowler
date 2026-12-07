package yetanothercandidate.superpupercrowler.analysisreport.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.service.BasicAnalysisReportService;

@Slf4j
@Component
public class BasicAnalysisReportListener {

    private final BasicAnalysisReportService service;

    @Autowired
    public BasicAnalysisReportListener(BasicAnalysisReportService service) {
        this.service = service;
    }

    @StreamListener(AnalysisReportService.basicAnalysisReportQueue)
    public void handle(@Payload BasicAnalysisReportDTO reportDTO) {
        long start = System.currentTimeMillis();
        log.info("Received message: {}", reportDTO);
        service.processBasicAnalysis(reportDTO);
        long duration = System.currentTimeMillis() - start;
        log.info("request:{}; analysisUUID:{}; basic report message successfully processed in {}ms",
                reportDTO.getRequestId(), reportDTO.getAnalysisLeadUUID(), duration);
    }
}
