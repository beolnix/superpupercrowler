package yetanothercandidate.superpupercrowler.analysisworker.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.service.BasicAnalysisService;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

@Slf4j
@Component
public class AnalysisWorkerListener {

    private final BasicAnalysisService basicAnalysisService;
    private final AnalysisWorkerUtils utils;

    @Autowired
    public AnalysisWorkerListener(BasicAnalysisService basicAnalysisService, AnalysisWorkerUtils utils) {
        this.basicAnalysisService = basicAnalysisService;
        this.utils = utils;
    }

    @StreamListener(AnalysisWorkerService.basicAnalysisQueue)
    public void handle(@Payload BasicAnalysisRequestDTO dto) {
        log.info("Received message: {}", dto);
        try {
            basicAnalysisService.processBasicAnalysis(dto.getUrl(), dto.getRequestId(), dto.getAnalysisLeadUUID());
        } catch (Exception e) {
            log.error("request:{}; Critical error during processing {} url for {}: {}",
                    dto.getRequestId(), dto.getUrl(), dto.getAnalysisLeadUUID(), e.getMessage(), e);
            utils.sendBasicAnalysisReport(BasicAnalysisReportDTO.builder()
                    .isSuccessful(false)
                    .error(e.getMessage())
                    .analysisLeadUUID(dto.getAnalysisLeadUUID())
                    .build()
            );
        };
    }
}
