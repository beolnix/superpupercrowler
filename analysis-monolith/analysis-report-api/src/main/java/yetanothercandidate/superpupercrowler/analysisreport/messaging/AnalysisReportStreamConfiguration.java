package yetanothercandidate.superpupercrowler.analysisreport.messaging;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.cloud.stream.function.StreamBridge;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;

/**
 * Sends messages to the real broker through {@link StreamBridge}.
 * The monolith provides its own in-process implementation instead.
 */
@Configuration
@ConditionalOnProperty(name = "monolith", matchIfMissing = true, havingValue = "false")
public class AnalysisReportStreamConfiguration {

    @Bean
    public AnalysisReportService analysisReportService(StreamBridge streamBridge) {
        return new AnalysisReportService() {
            @Override
            public MessageChannel reportTriggerQueue() {
                return new StreamBridgeChannel(streamBridge, reportTriggerQueue);
            }

            @Override
            public MessageChannel basicAnalysisReportQueue() {
                return new StreamBridgeChannel(streamBridge, basicAnalysisReportQueue);
            }

            @Override
            public MessageChannel loginFormAnalysisReportQueue() {
                return new StreamBridgeChannel(streamBridge, loginFormAnalysisReportQueue);
            }

        };
    }

    private static class StreamBridgeChannel implements MessageChannel {
        private final StreamBridge streamBridge;
        private final String destination;

        private StreamBridgeChannel(StreamBridge streamBridge, String destination) {
            this.streamBridge = streamBridge;
            this.destination = destination;
        }

        @Override
        public boolean send(Message<?> message) {
            return streamBridge.send(destination, message);
        }

        @Override
        public boolean send(Message<?> message, long timeout) {
            return send(message);
        }
    }
}
