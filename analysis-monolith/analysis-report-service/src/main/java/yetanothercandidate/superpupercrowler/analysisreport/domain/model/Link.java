package yetanothercandidate.superpupercrowler.analysisreport.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Link {
    private String url;
    private Boolean isReachable;
    private String error;
}
