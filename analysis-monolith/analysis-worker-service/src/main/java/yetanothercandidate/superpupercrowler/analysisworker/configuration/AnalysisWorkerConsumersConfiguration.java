package yetanothercandidate.superpupercrowler.analysisworker.configuration;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import yetanothercandidate.superpupercrowler.analysisworker.listener.AnalysisWorkerListener;
import yetanothercandidate.superpupercrowler.analysisworker.listener.LoginFormAnalysisListener;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;

import java.util.function.Consumer;

/**
 * Bean names are the function names referenced by
 * spring.cloud.function.definition and by the "&lt;name&gt;-in-0" bindings.
 * In the monolith the messages are delivered in-process, so nothing is bound to a broker.
 */
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisWorkerConsumersConfiguration {

    @Bean(AnalysisWorkerService.basicAnalysisQueue)
    public Consumer<BasicAnalysisRequestDTO> basicAnalysisConsumer(AnalysisWorkerListener listener) {
        return listener::handle;
    }

    @Bean(AnalysisWorkerService.loginFormAnalysisQueue)
    public Consumer<LoginFormAnalysisRequestDTO> loginFormAnalysisConsumer(LoginFormAnalysisListener listener) {
        return listener::handle;
    }
}
