package com.github.jjpotestad.demo;
import org.springframework.stereotype.Service;

import com.github.jjpotestad.logging.LogLevel;
import com.github.jjpotestad.logging.Loggable;
import com.github.jjpotestad.logging.StructuredLogger;
import com.github.jjpotestad.logging.StructuredLoggerFactory;

import java.util.Map;

@Service
public class HelloService {
    
    private final StructuredLogger log = StructuredLoggerFactory.getLogger(getClass());
    
    @Loggable
    public String greet(String name) {
        log.info("Saludo recibido", Map.of("name", name));
        return String.format("Hola, bienvenido %s!", name);
    }

    /**
     * Ejemplo de uso de log.warn() para registrar advertencias.
     */
    public String warnUser(String name) {
        log.warn("Advertencia para el usuario", Map.of("user", name, "reason", "ejemplo de advertencia"));
        return String.format("Advertencia procesada para %s", name);
    }

    /**
     * Ejemplo de uso de log.error() para registrar errores con una excepción.
     */
    public String causeError(String name) {
        RuntimeException e = new RuntimeException("Simulando un error para " + name);
        log.error("Error simulado al procesar saludo", e, Map.of("user", name, "errorType", "simulated"));
        throw e; // Propagar la excepción para que el controlador la maneje o Spring la capture
    }

    @Loggable(level = LogLevel.WARN)
    public String greetWithWarnAnnotation(String name) {
        return String.format("Saludo con anotación de advertencia para %s!", name);
    }

    @Loggable(level = LogLevel.DEBUG)
    public String greetWithDebugAnnotation(String name) {
        log.debug("Entrando al método greetWithDebugAnnotation", Map.of("name", name));
        return String.format("Hola, %s! Este es un saludo de depuración.", name);
    }
}
