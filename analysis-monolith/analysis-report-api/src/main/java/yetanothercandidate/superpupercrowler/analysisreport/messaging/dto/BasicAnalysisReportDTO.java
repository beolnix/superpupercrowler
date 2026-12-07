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
public class BasicAnalysisReportDTO {

    private String analysisLeadUUID;

    private String requestId;

    private String url;

    private Boolean isSuccessful;

    private String error;

    private String title;

    private String htmlDocumentVersion;

    private List<HeadingDTO> headings;

    private Long amountOfInternalLinks;

    private Long amountOfExternalLinks;
}
