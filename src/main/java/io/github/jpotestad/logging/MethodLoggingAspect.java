package io.github.jpotestad.logging;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
class MethodLoggingAspect {

    @Around("@annotation(loggable)")
    public Object intercept(ProceedingJoinPoint pjp, Loggable loggable) throws Throwable {
        Logger logger = LoggerFactory.getLogger(pjp.getTarget().getClass());
        String method = (pjp.getSignature()).toShortString();
        try {
            Object result = pjp.proceed();
            log(logger, loggable.level(), method + " executed");
            return result;
        } catch (Throwable ex) {
            log(logger, LogLevel.ERROR, method + " failed: " + ex.getClass().getSimpleName());
            throw ex;
        } 
    }

    private void log(Logger logger, LogLevel level, String msg) {
        switch (level) {
            case TRACE -> logger.trace(msg);
            case DEBUG -> logger.debug(msg);
            case WARN -> logger.warn(msg);
            case ERROR -> logger.error(msg);
            default -> logger.info(msg);
        }
    }
}
