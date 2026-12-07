package yetanothercandidate.superpupercrowler.analysislead.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@ApiModel("Analysis creation request DTO")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AnalysisLeadCreationRequestDTO {
    @ApiModelProperty("Analysis lead unique id in UUID format, must be generated on a client side.")
    private String uuid;

    @ApiModelProperty("URL to be analysed.")
    private String url;
}
