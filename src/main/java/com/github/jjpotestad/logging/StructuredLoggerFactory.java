package com.github.jjpotestad.logging;
public final class StructuredLoggerFactory {
    private StructuredLoggerFactory() {}
    public static StructuredLogger getLogger(Class<?> source) {
        return new Slf4jStructuredLogger(source);
    }
}
