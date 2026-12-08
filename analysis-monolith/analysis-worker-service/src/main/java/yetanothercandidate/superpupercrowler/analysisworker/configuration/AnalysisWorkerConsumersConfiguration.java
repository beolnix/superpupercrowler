package yetanothercandidate.superpupercrowler.analysisworker.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import yetanothercandidate.superpupercrowler.analysisworker.listener.AnalysisWorkerListener;
import yetanothercandidate.superpupercrowler.analysisworker.listener.LoginFormAnalysisListener;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;

import java.util.function.Consumer;

/**
 * Bean names are the function names referenced by
 * spring.cloud.function.definition and by the "<name>-in-0" bindings, they must differ from the destination names used with StreamBridge.
 * The binder (real broker or in-memory) is chosen by the deployment unit, not by this code.
 */
@Configuration
public class AnalysisWorkerConsumersConfiguration {

    @Bean
    public Consumer<BasicAnalysisRequestDTO> basicAnalysisConsumer(AnalysisWorkerListener listener) {
        return listener::handle;
    }

    @Bean
    public Consumer<LoginFormAnalysisRequestDTO> loginFormAnalysisConsumer(LoginFormAnalysisListener listener) {
        return listener::handle;
    }
}
