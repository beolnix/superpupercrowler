package yetanothercandidate.superpupercrowler.analysisreport.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;
import yetanothercandidate.superpupercrowler.analysisworker.Constants;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;

@Slf4j
@Component
public class ReportTriggerListener {

    private final StreamBridge streamBridge;

    @Autowired
    public ReportTriggerListener(StreamBridge streamBridge) {
        this.streamBridge = streamBridge;
    }

    public void handle(@Payload AnalysisReportGenerationTriggerDTO dto) {
        log.info("Received message: {}", dto);

        streamBridge.send(Constants.BASIC_ANALYSIS_QUEUE,
                    BasicAnalysisRequestDTO.builder()
                        .analysisLeadUUID(dto.getAnalysisLeadUUID())
                        .requestId(dto.getRequestId())
                        .url(dto.getUrl())
                        .build()
        );

        streamBridge.send(Constants.LOGIN_FORM_ANALYSIS_QUEUE,
                        LoginFormAnalysisRequestDTO.builder()
                        .analysisLeadUUID(dto.getAnalysisLeadUUID())
                        .requestId(dto.getRequestId())
                        .url(dto.getUrl())
                        .build()
        );
    }
}
