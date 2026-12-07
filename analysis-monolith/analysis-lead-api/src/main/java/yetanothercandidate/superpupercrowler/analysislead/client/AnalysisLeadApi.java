package yetanothercandidate.superpupercrowler.analysislead.client;

import io.swagger.annotations.*;
import org.springframework.cloud.netflix.feign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import yetanothercandidate.superpupercrowler.analysislead.Constants;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationResponseDTO;

@Api(value = "Analysis lead", description = "Analysis lead REST interface")
@FeignClient(Constants.FEIGN_CLIENT_NAME)
@RequestMapping(Constants.URL_ROOT)
public interface AnalysisLeadApi {

    @ApiOperation(
            value = "Method creates new analysis lead.",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @ApiResponses(value = {
            @ApiResponse(code = 400, message = "Bad request if: url passed in a wrong format; is not passed at all."),
            @ApiResponse(code = 201, message = "Analysis lead successfully created")
    })
    @RequestMapping(method = RequestMethod.POST, value = "/analysis-lead",
            consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    AnalysisLeadCreationResponseDTO createAnalysisLead(
            @RequestHeader(value=Constants.REQUEST_ID_HEADER, required = false) String requestId,
            @RequestBody AnalysisLeadCreationRequestDTO requestDTO
    );
}
