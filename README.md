# Spring Logging Demo

MVP simplificado (todo en un solo módulo) con **JDK 17** y **Spring Boot 3.4.3**.

## Ejecutar

```bash
mvn spring-boot:run
curl http://localhost:8080/hello?name=Julio
```

## Ejemplos

```java
@Loggable(level = LogLevel.DEBUG)
public void doWork() { ... }
```

```java
StructuredLogger log = StructuredLoggerFactory.getLogger(getClass());
log.info("Task done", Map.of("id", 1));
```

© Julio 2025
