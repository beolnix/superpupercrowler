package yetanothercandidate.superpupercrowler.analysisworker.listener;


import org.springframework.cloud.stream.annotation.Input;
import org.springframework.messaging.SubscribableChannel;
import yetanothercandidate.superpupercrowler.analysisworker.messaging.AnalysisWorkerService;

public interface AnalysisWorkerLocal {

    @Input(AnalysisWorkerService.basicAnalysisQueue)
    SubscribableChannel basicAnalysisQueue();

    @Input(AnalysisWorkerService.loginFormAnalysisQueue)
    SubscribableChannel loginFormAnalysisQueue();
}
