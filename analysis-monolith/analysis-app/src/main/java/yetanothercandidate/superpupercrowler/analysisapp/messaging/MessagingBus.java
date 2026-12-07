package yetanothercandidate.superpupercrowler.analysisapp.messaging;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import yetanothercandidate.superpupercrowler.analysisreport.listener.BasicAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.LoginFormAnalysisReportListener;
import yetanothercandidate.superpupercrowler.analysisreport.listener.ReportTriggerListener;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.AnalysisReportService;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.AnalysisReportGenerationTriggerDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.BasicAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisreport.messaging.dto.LoginFormAnalysisReportDTO;
import yetanothercandidate.superpupercrowler.analysisworker.listener.AnalysisWorkerListener;
import yetanothercandidate.superpupercrowler.analysisworker.listener.LoginFormAnalysisListener;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.BasicAnalysisRequestDTO;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.dto.LoginFormAnalysisRequestDTO;

/**
 * Take it as the embedded amqp compatible message broker.
 * The real broker is provided like independent deployment unit if you would like to try.
 */
@Configuration
public class MessagingBus {

    // report service
    @Autowired
    @Lazy
    private BasicAnalysisReportListener basicAnalysisReportListener;

    @Autowired
    @Lazy
    private ReportTriggerListener reportTriggerListener;

    @Autowired
    @Lazy
    private LoginFormAnalysisReportListener loginFormAnalysisReportListener;

    // worker service
    @Autowired
    @Lazy
    private LoginFormAnalysisListener loginFormAnalysisListener;

    @Autowired
    @Lazy
    private AnalysisWorkerListener analysisWorkerListener;

    @Bean
    public AnalysisReportService generateAnalysisReportService() {
        return new AnalysisReportService() {
            @Override
            public MessageChannel reportTriggerQueue() {
                return new MessageChannel() {
                    @Override
                    public boolean send(Message<?> message) {
                        reportTriggerListener.handle((AnalysisReportGenerationTriggerDTO) message.getPayload());
                        return true;
                    }

                    @Override
                    public boolean send(Message<?> message, long l) {
                        return send(message);
                    }
                };
            }

            @Override
            public MessageChannel basicAnalysisReportQueue() {
                return new MessageChannel() {
                    @Override
                    public boolean send(Message<?> message) {
                        basicAnalysisReportListener.handle((BasicAnalysisReportDTO) message.getPayload());
                        return true;
                    }

                    @Override
                    public boolean send(Message<?> message, long l) {
                        return send(message);
                    }
                };
            }

            @Override
            public MessageChannel loginFormAnalysisReportQueue() {
                return new MessageChannel() {
                    @Override
                    public boolean send(Message<?> message) {
                        loginFormAnalysisReportListener.handle((LoginFormAnalysisReportDTO) message.getPayload());
                        return true;
                    }

                    @Override
                    public boolean send(Message<?> message, long l) {
                        return send(message);
                    }
                };
            }
        };
    }

    @Bean
    public AnalysisWorkerService generateAnalysisWorkerService() {
        return new AnalysisWorkerService() {
            @Override
            public MessageChannel basicAnalysisQueue() {
                return new MessageChannel() {
                    @Override
                    public boolean send(Message<?> message) {
                        analysisWorkerListener.handle((BasicAnalysisRequestDTO)message.getPayload());
                        return true;
                    }

                    @Override
                    public boolean send(Message<?> message, long l) {
                        return send(message);
                    }
                };
            }

            @Override
            public MessageChannel loginFormAnalysisQueue() {
                return new MessageChannel() {
                    @Override
                    public boolean send(Message<?> message) {
                        loginFormAnalysisListener.handle((LoginFormAnalysisRequestDTO)message.getPayload());
                        return true;
                    }

                    @Override
                    public boolean send(Message<?> message, long l) {
                        return send(message);
                    }
                };
            }
        };
    }
}
