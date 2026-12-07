package yetanothercandidate.superpupercrowler.analysisworker.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jsoup.nodes.Document;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

import jakarta.validation.constraints.NotNull;

@Slf4j
@Component
public class LoginFormAnalysisService {

    private final AnalysisWorkerUtils utils;

    @Autowired
    public LoginFormAnalysisService(AnalysisWorkerUtils utils) {
        this.utils = utils;
    }

    public void processLoginFormAnalysis(String url, String requestId, String analysisLeadUUID) throws ProcessingAborted {
        Document doc = utils.retriveContent(url);
        log.info("request:{}; report:{}; the content of the page received: {} symbols",
                requestId, analysisLeadUUID, doc.body().toString().length());

        Boolean hasLoginForm = hasDocumentLoginForm(doc);

        LoginFormAnalysisReportDTO reportDTO = LoginFormAnalysisReportDTO.builder()
                .analysisLeadUUID(analysisLeadUUID)
                .isSuccessful(true)
                .requestId(requestId)
                .url(url)
                .hasLoginForm(hasLoginForm).build();

        log.info("request:{}; report:{}; Processing completed successfully, sending out login form report DTO: {}",
                requestId, analysisLeadUUID, reportDTO);
        utils.sendLoginFormAnalysisReport(reportDTO);
    }

    private boolean hasDocumentLoginForm(@NotNull Document doc) {
        String plainStr = doc.toString();
        if (StringUtils.isBlank(plainStr)) {
            return false;
        }

        String plainUpperCasedHtmlStr = plainStr.toUpperCase();
        return plainUpperCasedHtmlStr.contains("LOGIN") &&
                (plainUpperCasedHtmlStr.contains("TYPE=\"PASSWORD\"") || plainUpperCasedHtmlStr.contains("TYPE='PASSWORD'"));
    }
}
