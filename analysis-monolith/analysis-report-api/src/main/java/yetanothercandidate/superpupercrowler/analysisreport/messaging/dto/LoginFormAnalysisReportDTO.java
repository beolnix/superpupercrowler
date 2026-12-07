package yetanothercandidate.superpupercrowler.analysisreport.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LoginFormAnalysisReportDTO {

    private String analysisLeadUUID;

    private String requestId;

    private String url;

    private Boolean isSuccessful;

    private String errorMessage;

    private Boolean hasLoginForm;
}
