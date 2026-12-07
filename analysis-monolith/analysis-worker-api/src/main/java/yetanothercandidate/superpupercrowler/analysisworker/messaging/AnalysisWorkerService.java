package yetanothercandidate.superpupercrowler.analysisworker.messaging;


import org.springframework.cloud.stream.annotation.Output;
import org.springframework.messaging.MessageChannel;

public interface AnalysisWorkerService {

    String basicAnalysisQueue = "basicAnalysisQueue";
    String loginFormAnalysisQueue = "loginFormAnalysisQueue";

    @Output(basicAnalysisQueue)
    MessageChannel basicAnalysisQueue();

    @Output(loginFormAnalysisQueue)
    MessageChannel loginFormAnalysisQueue();
}
