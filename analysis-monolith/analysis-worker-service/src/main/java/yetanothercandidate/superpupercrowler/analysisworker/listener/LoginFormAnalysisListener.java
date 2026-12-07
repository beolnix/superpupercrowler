package yetanothercandidate.superpupercrowler.analysisworker.listener;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.stream.annotation.StreamListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.service.LoginFormAnalysisService;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

@Slf4j
@Component
public class LoginFormAnalysisListener {

    private final LoginFormAnalysisService loginFormAnalysisService;
    private final AnalysisWorkerUtils utils;

    @Autowired
    public LoginFormAnalysisListener(LoginFormAnalysisService loginFormAnalysisService, AnalysisWorkerUtils utils) {
        this.loginFormAnalysisService = loginFormAnalysisService;
        this.utils = utils;
    }

    @StreamListener(AnalysisWorkerService.loginFormAnalysisQueue)
    public void handle(@Payload LoginFormAnalysisRequestDTO dto) {
        log.info("Received message: {}", dto);
        try {
            loginFormAnalysisService.processLoginFormAnalysis(dto.getUrl(), dto.getRequestId(), dto.getAnalysisLeadUUID());
        } catch (Exception e) {
            log.error("request:{}; Critical error during processing {} url for {}: {}",
                    dto.getRequestId(), dto.getUrl(), dto.getAnalysisLeadUUID(), e.getMessage(), e);
            utils.sendLoginFormAnalysisReport(LoginFormAnalysisReportDTO.builder()
                    .isSuccessful(false)
                    .errorMessage(e.getMessage())
                    .analysisLeadUUID(dto.getAnalysisLeadUUID())
                    .build()
            );
        };
    }
}
