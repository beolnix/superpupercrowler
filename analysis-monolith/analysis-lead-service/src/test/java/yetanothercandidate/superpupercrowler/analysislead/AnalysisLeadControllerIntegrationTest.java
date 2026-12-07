package yetanothercandidate.superpupercrowler.analysislead;

import de.flapdoodle.embed.mongo.MongodExecutable;
import de.flapdoodle.embed.mongo.MongodProcess;
import de.flapdoodle.embed.mongo.MongodStarter;
import de.flapdoodle.embed.mongo.config.IMongodConfig;
import de.flapdoodle.embed.mongo.config.MongodConfigBuilder;
import de.flapdoodle.embed.mongo.config.Net;
import de.flapdoodle.embed.mongo.distribution.Version;
import de.flapdoodle.embed.process.runtime.Network;
import lombok.extern.slf4j.Slf4j;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.junit4.SpringRunner;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationRequestDTO;
import yetanothercandidate.superpupercrowler.analysislead.dto.AnalysisLeadCreationResponseDTO;

import java.io.IOException;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

@Slf4j
@RunWith(SpringRunner.class)
@Import(Application.class)
@ActiveProfiles("integration")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class AnalysisLeadControllerIntegrationTest {

    private static String bindIp = "localhost";
    private static final int MONGO_TEST_PORT = 27028;

    private static MongodProcess mongoProcess;
    private static MongodExecutable mongodExecutable;

    private final static String VALID_URL = "http://google.com";
    private final static String VALID_UUID = "154194fb-12b5-4351-8553-81bdf6232704";

    @Autowired
    private TestRestTemplate restTemplate;

    private String baseUrl = "/api/v1/";

    @BeforeClass
    public static void initializeDB() throws IOException {
        MongodStarter starter = MongodStarter.getDefaultInstance();
        IMongodConfig mongodConfig = new MongodConfigBuilder()
                .version(Version.Main.PRODUCTION)
                .net(new Net(bindIp, MONGO_TEST_PORT, Network.localhostIsIPv6()))
                .build();

        mongodExecutable = starter.prepare(mongodConfig);
        mongoProcess = mongodExecutable.start();
    }

    @AfterClass
    public static void shutdownDB() throws InterruptedException {
        if (mongodExecutable != null)
            mongodExecutable.stop();
        mongoProcess.stop();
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
