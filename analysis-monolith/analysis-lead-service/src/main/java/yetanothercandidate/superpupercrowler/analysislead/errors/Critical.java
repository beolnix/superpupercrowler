package yetanothercandidate.superpupercrowler.analysislead.errors;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
public class Critical extends RuntimeException {
    public Critical(Throwable cause) {
        super(cause);
    }
}
