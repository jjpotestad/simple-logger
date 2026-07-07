package com.github.jjpotestad.logging;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Map;
import java.util.StringJoiner;

class Slf4jStructuredLogger implements StructuredLogger {

    private final Logger logger;
    Slf4jStructuredLogger(Class<?> source) { this.logger = LoggerFactory.getLogger(source); }

    @Override public void info(String message, Map<String, ?> kv) { if (logger.isInfoEnabled()) logger.info(format(message, kv)); }
    @Override public void warn(String message, Map<String, ?> kv) { if (logger.isWarnEnabled()) logger.warn(format(message, kv)); }
    @Override public void error(String message, Throwable t, Map<String, ?> kv) { logger.error(format(message, kv), t); }
    @Override public void debug(String message, Map<String, ?> kv) { if (logger.isDebugEnabled()) logger.debug(format(message, kv)); }

    private String format(String message, Map<String, ?> kv) {
        if (kv == null || kv.isEmpty()) return message;
        StringJoiner joiner = new StringJoiner(",", "{", "}");
        kv.forEach((k,v)-> joiner.add('\"'+k+'\"'+":"+'"'+v+'"'));
        return message + " " + joiner;
    }
}
