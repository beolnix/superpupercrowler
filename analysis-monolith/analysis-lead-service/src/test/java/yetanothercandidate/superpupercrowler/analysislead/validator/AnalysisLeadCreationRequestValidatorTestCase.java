package yetanothercandidate.superpupercrowler.analysislead.validator;

import org.junit.Test;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.errors.URLEmpty;
import yetanothercandidate.superpupercrowler.analysislead.errors.URLWrongFormat;
import yetanothercandidate.superpupercrowler.analysislead.errors.UUIDEmpty;
import yetanothercandidate.superpupercrowler.analysislead.errors.UUIDWrongFormat;

public class AnalysisLeadCreationRequestValidatorTestCase {

    private final static String VALID_URL = "http://google.com";
    private final static String VALID_UUID = "154194fb-12b5-4351-8553-81bdf6232704";

    private AnalysisLeadCreationRequestValidator validator = new AnalysisLeadCreationRequestValidator();

    @Test
    public void validateCreationRequestSmokeTest() {
        // given
        AnalysisLeadCreationRequestDTO validRequestDTO = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid(VALID_UUID)
                .build();

        // when
        validator.validateCreationRequest(validRequestDTO, "123");

        // then
        // no exception thrown as the request is valid
    }

    @Test(expected = URLEmpty.class)
    public void validateCreationRequestWithEmptyUrl() {
        // given
        AnalysisLeadCreationRequestDTO requestWithEmptyUrl = AnalysisLeadCreationRequestDTO.builder()
                .url("")
                .uuid(VALID_UUID)
                .build();

        // when
        validator.validateCreationRequest(requestWithEmptyUrl, "123");

        // then
        // URLEmpty.class is thrown during validation because url is empty
    }

    @Test(expected = URLWrongFormat.class)
    public void validateCreationRequestWithUrlInWrongFormat() {
        // given
        AnalysisLeadCreationRequestDTO requestWithUrlInWrongFormat = AnalysisLeadCreationRequestDTO.builder()
                .url("google.com")
                .uuid(VALID_UUID)
                .build();

        // when
        validator.validateCreationRequest(requestWithUrlInWrongFormat, "123");

        // then
        // URLEmpty.class is thrown during validation because url is in wrong format
    }

    @Test(expected = UUIDEmpty.class)
    public void validateCreationRequestWithEmptyUUID() {
        // given
        AnalysisLeadCreationRequestDTO requestWithEmptyUUID = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid("")
                .build();

        // when
        validator.validateCreationRequest(requestWithEmptyUUID, "123");

        // then
        // UUIDEmpty.class is thrown during validation because uuid is empty
    }

    @Test(expected = UUIDWrongFormat.class)
    public void validateCreationRequestWithUUIDInWrongFormat() {
        // given
        AnalysisLeadCreationRequestDTO requestWithUUIDInWrongFormat = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid("123")
                .build();

        // when
        validator.validateCreationRequest(requestWithUUIDInWrongFormat, "123");

        // then
        // UUIDWrongFormat.class is thrown during validation because uuid is in wrong format
    }

}