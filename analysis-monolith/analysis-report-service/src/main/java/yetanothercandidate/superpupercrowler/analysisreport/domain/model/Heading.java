package yetanothercandidate.superpupercrowler.analysisreport.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Heading {
    private Integer level;
    private Long amount;
}
