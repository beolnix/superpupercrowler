package yetanothercandidate.superpupercrowler.analysisreport.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;

@Slf4j
@Component
public class ReportTriggerListener {

    @Autowired
    private AnalysisWorkerService analysisWorkerService;

    @StreamListener(AnalysisReportService.reportTriggerQueue)
    public void handle(@Payload AnalysisReportGenerationTriggerDTO dto) {
        log.info("Received message: {}", dto);

        analysisWorkerService.basicAnalysisQueue().send(
                MessageBuilder.withPayload(
                    BasicAnalysisRequestDTO.builder()
                        .analysisLeadUUID(dto.getAnalysisLeadUUID())
                        .requestId(dto.getRequestId())
                        .url(dto.getUrl())
                        .build()
                ).build()
        );

        analysisWorkerService.loginFormAnalysisQueue().send(
                MessageBuilder.withPayload(
                        LoginFormAnalysisRequestDTO.builder()
                        .analysisLeadUUID(dto.getAnalysisLeadUUID())
                        .requestId(dto.getRequestId())
                        .url(dto.getUrl())
                        .build()
                ).build()
        );
    }
}
