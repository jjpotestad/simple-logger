package io.github.jpotestad.demo;
import io.github.jpotestad.logging.Loggable;
import io.github.jpotestad.logging.StructuredLogger;
import io.github.jpotestad.logging.StructuredLoggerFactory;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class HelloService {
    
    private final StructuredLogger log = StructuredLoggerFactory.getLogger(getClass());
    
    @Loggable
    public String greet(String name) {
        log.info("Saludo recibido", Map.of("name", name));
        return String.format("Hola, bienvenido %s!", name);
    }
}
