package yetanothercandidate.superpupercrowler.analysislead.validator;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.errors.*;

import jakarta.validation.constraints.NotNull;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.UUID;

// TODO: there is a @Valid annotation in spring which is supposed to be used whenever you need to validate request,
//       so another round of the refactoring is to use it, but from my perspective it is on a brick of true code and
//       some magic which I usually trying to avoid and keep things simple (told the guy who added feign/hystrix/ribbon as the dependency - HAHAHA)
@Slf4j
@Component
public class AnalysisLeadCreationRequestValidator {

    /**
     * Method throws exception if the requestDTO is not valid
     * @param requestDTO dto to validate
     * @param requestId id of the request
     */
    public void validateCreationRequest(AnalysisLeadCreationRequestDTO requestDTO, @NotNull String requestId) {
        validateRequestBody(requestDTO, requestId);
        validateUrl(requestDTO, requestId);
        validateUUID(requestDTO, requestId);
    }

    private void validateUUID(AnalysisLeadCreationRequestDTO requestDTO, String requestId) {
        if (StringUtils.isBlank(requestDTO.getUuid())) {
            log.error("Analysis lead Id has not been provided. RequestId: {}, RequestBody: {}", requestId, requestDTO);
            throw new UUIDEmpty();
        }

        if (!isUUIDValid(requestDTO.getUuid())) {
            log.error("Analysis lead Id has been provided in wrong format. RequestId {}, RequestBody: {}", requestId, requestDTO);
            throw new UUIDWrongFormat();
        }
    }

    private void validateUrl(AnalysisLeadCreationRequestDTO requestDTO, String requestId) {
        if (StringUtils.isBlank(requestDTO.getUrl())) {
            log.error("URL to be analysed has not been provided. RequestId {}, RequestBody {}", requestId, requestDTO);
            throw new URLEmpty();
        }

        if (!isURLValid(requestDTO.getUrl())) {
            log.error("URL to be analysed has been provided in wrong format. RequestId {}, RequestBody: {}", requestId, requestDTO);
            throw new URLWrongFormat();
        }
    }

    private void validateRequestBody(AnalysisLeadCreationRequestDTO requestDTO, String requestId) {
        if (requestDTO == null) {
            log.error("Empty request body received. RequestId: {}", requestId);
            throw new EmptyRequestBody();
        }
    }

    private boolean isURLValid(@NotNull String urlStr) {
        try {
            URL url = new URL(urlStr);
            return true;
        } catch (MalformedURLException e) {
            return false;
        }
    }

    private boolean isUUIDValid(@NotNull String uuidStr) {
        try {
            UUID uuid = UUID.fromString(uuidStr);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
