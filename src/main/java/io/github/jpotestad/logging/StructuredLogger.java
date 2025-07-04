package io.github.jpotestad.logging;
import java.util.Map;
public interface StructuredLogger {
    void info(String message, Map<String, ?> kv);
    void warn(String message, Map<String, ?> kv);
    void error(String message, Throwable t, Map<String, ?> kv);
}
