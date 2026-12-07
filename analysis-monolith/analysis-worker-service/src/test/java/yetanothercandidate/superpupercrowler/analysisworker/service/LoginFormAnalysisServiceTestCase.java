package yetanothercandidate.superpupercrowler.analysisworker.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.mockito.junit.jupiter.MockitoSettings;
import org.mockito.quality.Strictness;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
@MockitoSettings(strictness = Strictness.LENIENT)
public class LoginFormAnalysisServiceTestCase {

    @Mock
    private AnalysisWorkerUtils utils;

    @InjectMocks
    private LoginFormAnalysisService service;

    @Captor
    ArgumentCaptor<LoginFormAnalysisReportDTO> captor = ArgumentCaptor.forClass(LoginFormAnalysisReportDTO.class);

    @BeforeEach
    public void init() {
        Mockito.reset(utils);
    }

    @Test
    public void noLoginForm() throws Exception {
        // given
        Mockito.when(utils.retriveContent(any())).thenReturn(StubUtils.getValidHtml4Document());

        // when
        service.processLoginFormAnalysis("http://internal.com", "123", "123");

        // then
        Mockito.verify(utils, Mockito.atLeastOnce()).sendLoginFormAnalysisReport(captor.capture());
        LoginFormAnalysisReportDTO result = captor.getValue();
        assertNotNull(result);
        assertTrue(result.getIsSuccessful());
        assertFalse(result.getHasLoginForm());
    }

    @Test
    public void githubLoginForm() throws Exception {
        // given
        Mockito.when(utils.retriveContent(any())).thenReturn(StubUtils.getGithubLoginFormPageDocument());

        // when
        service.processLoginFormAnalysis("http://internal.com", "123", "123");

        // then
        Mockito.verify(utils, Mockito.atLeastOnce()).sendLoginFormAnalysisReport(captor.capture());
        LoginFormAnalysisReportDTO result = captor.getValue();
        assertNotNull(result);
        assertTrue(result.getIsSuccessful());
        assertTrue(result.getHasLoginForm());
    }

    @Test
    public void spiegelLoginForm() throws Exception {
        // given
        Mockito.when(utils.retriveContent(any())).thenReturn(StubUtils.getSpiegelLoginFormPageDocument());

        // when
        service.processLoginFormAnalysis("http://internal.com", "123", "123");

        // then
        Mockito.verify(utils, Mockito.atLeastOnce()).sendLoginFormAnalysisReport(captor.capture());
        LoginFormAnalysisReportDTO result = captor.getValue();
        assertNotNull(result);
        assertTrue(result.getIsSuccessful());
        assertTrue(result.getHasLoginForm());
    }

}
