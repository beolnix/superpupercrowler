package yetanothercandidate.superpupercrowler.analysisreport.client;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import org.springframework.cloud.netflix.feign.FeignClient;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseStatus;
import yetanothercandidate.superpupercrowler.analysisreport.Constants;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO;

@Api(value = "Analysis report", description = "Analysis report REST interface")
@FeignClient(Constants.FEIGN_CLIENT_NAME)
@RequestMapping(Constants.URL_ROOT)
public interface AnalysisReportApi {

    @ApiOperation(
            value = "Method returns basic analysis report if it has been received for provided analysis lead UUID.",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @ApiResponses(value = {
            @ApiResponse(code = 404, message = "Basic Analysis report has not yet been received for provided analysis lead UUID"),
            @ApiResponse(code = 200, message = "Basic analysis report has been found")
    })
    @RequestMapping(method = RequestMethod.GET, value = "/basic-analysis-report/{analysisLeadUUID}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public BasicAnalysisReportDTO getBasicAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID);

    @ApiOperation(
            value = "Method returns login form analysis report if it has been received for provided analysis lead UUID.",
            produces = MediaType.APPLICATION_JSON_VALUE,
            consumes = MediaType.APPLICATION_JSON_VALUE
    )
    @ApiResponses(value = {
            @ApiResponse(code = 404, message = "Login form Analysis report has not yet been received for provided analysis lead UUID"),
            @ApiResponse(code = 200, message = "Login form analysis report has been found")
    })
    @RequestMapping(method = RequestMethod.GET, value = "/login-form-analysis-report/{analysisLeadUUID}",
            produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.OK)
    public LoginFormAnalysisReportDTO getLoginFormAnalysisReport(@PathVariable("analysisLeadUUID") String analysisLeadUUID);
}
