package yetanothercandidate.superpupercrowler.analysislead.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(description = "Analysis creation request DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnalysisLeadCreationRequestDTO {
    @Schema(description = "Analysis lead unique id in UUID format, must be generated on a client side.")
    private String uuid;

    @Schema(description = "URL to be analysed.")
    private String url;
}
