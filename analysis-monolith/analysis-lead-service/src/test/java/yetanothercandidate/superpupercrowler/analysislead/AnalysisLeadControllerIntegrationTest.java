package yetanothercandidate.superpupercrowler.analysislead;

import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.mongo.transitions.Mongod;
import de.flapdoodle.embed.mongo.transitions.RunningMongodProcess;
import de.flapdoodle.reverse.StateID;
import de.flapdoodle.reverse.TransitionWalker;
import de.flapdoodle.reverse.transitions.Start;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.rest.dto.AnalysisLeadCreationResponseDTO;


import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Slf4j
@Import(Application.class)
@ActiveProfiles("integration")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AnalysisLeadControllerIntegrationTest {

    private static String bindIp = "localhost";
    private static final int MONGO_TEST_PORT = 27028;


    private final static String VALID_URL = "http://google.com";
    private final static String VALID_UUID = "154194fb-12b5-4351-8553-81bdf6232704";

    @Autowired
    private TestRestTemplate restTemplate;

    private String baseUrl = "/api/v1/";

    private static TransitionWalker.ReachedState<RunningMongodProcess> mongoProcess;

    @BeforeAll
    public static void initializeDB() throws Exception {
        Mongod mongod = Mongod.builder()
                .net(Start.to(Net.class).initializedWith(Net.of(bindIp, MONGO_TEST_PORT, de.flapdoodle.net.Net.localhostIsIPv6())))
                .build();
        mongoProcess = mongod.transitions(Version.Main.V8_0)
                .walker()
                .initState(StateID.of(RunningMongodProcess.class));
    }

    @AfterAll
    public static void shutdownDB() {
        if (mongoProcess != null) {
            mongoProcess.close();
        }
    }

    @Test
    public void smokeTest() {
        // given
        AnalysisLeadCreationRequestDTO requestDTO = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid(VALID_UUID)
                .build();

        // when
        ResponseEntity<AnalysisLeadCreationResponseDTO> responseDTO =
                restTemplate.postForEntity(baseUrl + "/analysis-lead", requestDTO, AnalysisLeadCreationResponseDTO.class);

        // then
        log.info("Response received: {}", responseDTO);
        assertEquals(HttpStatus.CREATED, responseDTO.getStatusCode());
        assertNotNull(responseDTO.getBody());
        assertNotNull(responseDTO.getBody().getCreatedAt());
    }

    @Test
    public void requestWithEmptyURL() {
        // given
        AnalysisLeadCreationRequestDTO requestWithEmptyURL = AnalysisLeadCreationRequestDTO.builder()
                .url("")
                .uuid(VALID_UUID)
                .build();

        // when
        ResponseEntity<AnalysisLeadCreationResponseDTO> responseDTO =
                restTemplate.postForEntity(baseUrl + "/analysis-lead", requestWithEmptyURL, AnalysisLeadCreationResponseDTO.class);

        // then
        log.info("Response received: {}", responseDTO);
        assertEquals(HttpStatus.BAD_REQUEST, responseDTO.getStatusCode());
    }

    @Test
    public void requestWithURLInWrongFormat() {
        // given
        AnalysisLeadCreationRequestDTO requestWithURLInWrongFormat = AnalysisLeadCreationRequestDTO.builder()
                .url("google.com")
                .uuid(VALID_UUID)
                .build();

        // when
        ResponseEntity<AnalysisLeadCreationResponseDTO> responseDTO =
                restTemplate.postForEntity(baseUrl + "/analysis-lead", requestWithURLInWrongFormat, AnalysisLeadCreationResponseDTO.class);

        // then
        log.info("Response received: {}", responseDTO);
        assertEquals(HttpStatus.BAD_REQUEST, responseDTO.getStatusCode());
    }

    @Test
    public void requestWithEmptyUUID() {
        // given
        AnalysisLeadCreationRequestDTO requestWithEmptyUUID = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid("")
                .build();

        // when
        ResponseEntity<AnalysisLeadCreationResponseDTO> responseDTO =
                restTemplate.postForEntity(baseUrl + "/analysis-lead", requestWithEmptyUUID, AnalysisLeadCreationResponseDTO.class);

        // then
        log.info("Response received: {}", responseDTO);
        assertEquals(HttpStatus.BAD_REQUEST, responseDTO.getStatusCode());
    }

    @Test
    public void requestWithUUIDInWrongFormat() {
        // given
        AnalysisLeadCreationRequestDTO requestWithUUIDInWrongFormat = AnalysisLeadCreationRequestDTO.builder()
                .url(VALID_URL)
                .uuid("")
                .build();

        // when
        ResponseEntity<AnalysisLeadCreationResponseDTO> responseDTO =
                restTemplate.postForEntity(baseUrl + "/analysis-lead", requestWithUUIDInWrongFormat, AnalysisLeadCreationResponseDTO.class);

        // then
        log.info("Response received: {}", responseDTO);
        assertEquals(HttpStatus.BAD_REQUEST, responseDTO.getStatusCode());
    }
}
