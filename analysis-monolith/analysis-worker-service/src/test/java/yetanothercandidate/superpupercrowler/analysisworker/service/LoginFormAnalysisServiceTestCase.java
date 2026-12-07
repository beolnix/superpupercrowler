package yetanothercandidate.superpupercrowler.analysisworker.service;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.*;
import org.mockito.runners.MockitoJUnitRunner;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.service.utils.AnalysisWorkerUtils;

import static org.junit.Assert.*;
import static org.mockito.Matchers.any;

@RunWith(MockitoJUnitRunner.class)
public class LoginFormAnalysisServiceTestCase {

    @Mock
    private AnalysisWorkerUtils utils;

    @InjectMocks
    private LoginFormAnalysisService service;

    @Captor
    ArgumentCaptor<LoginFormAnalysisReportDTO> captor = ArgumentCaptor.forClass(LoginFormAnalysisReportDTO.class);

    @Before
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
