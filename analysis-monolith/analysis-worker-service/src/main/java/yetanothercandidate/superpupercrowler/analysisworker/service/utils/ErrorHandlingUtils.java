package yetanothercandidate.superpupercrowler.analysisworker.service.utils;

import yetanothercandidate.superpupercrowler.analysisworker.error.ProcessingAborted;

import java.util.function.Supplier;

public class ErrorHandlingUtils {

    public static <T> T logAndReThrow(Supplier<T> c, String url) throws ProcessingAborted {
        try {
            return c.get();
        } catch (Exception e) {
            String msg = "Can't parse document from "+url+" url.";
            throw new ProcessingAborted(msg, e);
        }
    }
}
