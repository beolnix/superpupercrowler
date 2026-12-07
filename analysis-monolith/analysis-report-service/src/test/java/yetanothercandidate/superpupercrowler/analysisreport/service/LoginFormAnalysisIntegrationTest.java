package yetanothercandidate.superpupercrowler.analysisreport.service;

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
import yetanothercandidate.superpupercrowler.analysisreport.listener.BasicAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.LoginFormAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.HeadingDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;

import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
@Import(Application.class)
@ActiveProfiles("integration")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class LoginFormAnalysisIntegrationTest {

    private static String mongoHost = "localhost";
    private static Integer mongoPort = 27028;


    private final static String VALID_URL = "http://google.com";

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private LoginFormAnalysisReportListener loginFormAnalysisReportListener;

    @Autowired
    private BasicAnalysisReportListener basicAnalysisReportListener;

    private String loginFormUrl = "/api/v1/login-form-analysis-report/";
    private String basicUrl = "/api/v1/basic-analysis-report/";

    private static TransitionWalker.ReachedState<RunningMongodProcess> mongoProcess;

    @BeforeAll
    public static void initializeDB() throws Exception {
        Mongod mongod = Mongod.builder()
                .net(Start.to(Net.class).initializedWith(Net.of(mongoHost, mongoPort, de.flapdoodle.net.Net.localhostIsIPv6())))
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

    /**
     * This is to test transformation chain: msgDTO -> domain -> clientDTO
     */
    @Test
    public void transformationTestForLoginFormAnalysisReport() {
        // given
        String uuid = UUID.randomUUID().toString();
        LoginFormAnalysisReportDTO msgDTO = LoginFormAnalysisReportDTO.builder()
                .analysisLeadUUID(uuid)
                .url(VALID_URL)
                .isSuccessful(true)
                .hasLoginForm(true)
                .build();

        // when
        loginFormAnalysisReportListener.handle(msgDTO);
        ResponseEntity<yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO> response =
                restTemplate.getForEntity(loginFormUrl + uuid, yetanothercandidate.superpupercrowler.analysisreport.client.dto.LoginFormAnalysisReportDTO.class);

        // then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(msgDTO.getAnalysisLeadUUID(), response.getBody().getAnalysisLeadUUID());
        assertEquals(msgDTO.getUrl(), response.getBody().getUrl());
        assertEquals(msgDTO.getIsSuccessful(), response.getBody().getIsSuccessful());
        assertEquals(msgDTO.getHasLoginForm(), response.getBody().getHasLoginForm());
    }

    /**
     * This is to test transformation chain: msgDTO -> domain -> clientDTO
     */
    @Test
    public void transformationTestForBasicAnalysisReport() {
        // given
        String uuid = UUID.randomUUID().toString();
        BasicAnalysisReportDTO msgDTO = BasicAnalysisReportDTO.builder()
                .analysisLeadUUID(uuid)
                .url(VALID_URL)
                .isSuccessful(true)
                .amountOfExternalLinks(123L)
                .amountOfInternalLinks(321L)
                .htmlDocumentVersion("HTML 5")
                .headings(IntStream.range(1, 5)
                        .mapToObj(i -> new HeadingDTO(i, (long)i * 10))
                        .collect(Collectors.toList()))
                .title("test title")
                .requestId("123")
                .build();

        // when
        basicAnalysisReportListener.handle(msgDTO);
        ResponseEntity<yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO> response =
                restTemplate.getForEntity(basicUrl + uuid, yetanothercandidate.superpupercrowler.analysisreport.client.dto.BasicAnalysisReportDTO.class);

        // then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(msgDTO.getAnalysisLeadUUID(), response.getBody().getAnalysisLeadUUID());
        assertEquals(msgDTO.getUrl(), response.getBody().getUrl());
        assertEquals(msgDTO.getIsSuccessful(), response.getBody().getIsSuccessful());
        assertEquals(msgDTO.getAmountOfExternalLinks(), response.getBody().getAmountOfExternalLinks());
        assertEquals(msgDTO.getAmountOfInternalLinks(), response.getBody().getAmountOfInternalLinks());
        assertEquals(msgDTO.getHtmlDocumentVersion(), response.getBody().getHtmlDocumentVersion());
        assertEquals(msgDTO.getTitle(), response.getBody().getTitle());

        Map<Integer, Long> msgHeadings = msgDTO.getHeadings().stream().collect(Collectors.toMap(HeadingDTO::getLevel, HeadingDTO::getAmount));
        Map<Integer, Long> clientHeadings = response.getBody().getHeadingsInfo().stream().collect(Collectors.toMap(yetanothercandidate.superpupercrowler.analysisreport.client.dto.HeadingDTO::getLevel, yetanothercandidate.superpupercrowler.analysisreport.client.dto.HeadingDTO::getAmount));
        assertEquals(msgHeadings, clientHeadings);
    }
}
