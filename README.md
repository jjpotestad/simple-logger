# Simple Logger Demo
Api para logger simplificado con demo de uso

## Author jjpotestad@github
## Date 6/7/2026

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