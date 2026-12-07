package yetanothercandidate.superpupercrowler.analysisreport.utils;

import lombok.extern.slf4j.Slf4j;

import java.util.function.Supplier;

@Slf4j
public class Utils {

    // don't miss errors, dude!
    public static <T> T logAndReThrow(Supplier<T> c) {
        try {
            return c.get();
        } catch (Exception e) {
            log.error(e.getMessage(), e);
            throw e;
        }
    }
}
