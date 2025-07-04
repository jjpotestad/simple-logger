package io.github.jpotestad.logging;
import java.lang.annotation.*;
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@Documented
public @interface Loggable {
    LogLevel level() default LogLevel.INFO;
    boolean timed() default true;
}
