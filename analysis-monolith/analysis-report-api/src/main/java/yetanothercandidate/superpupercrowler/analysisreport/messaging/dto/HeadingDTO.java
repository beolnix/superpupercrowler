package yetanothercandidate.superpupercrowler.analysisreport.messaging.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class HeadingDTO {
    private Integer level;
    private Long amount;
}
