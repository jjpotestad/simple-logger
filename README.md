COMPONENTE - simple-logger
---

## Descripción: Api para logger simplificado con demo de uso

---

## Tecnologías empleadas 
- `Java JDK v21`
- `Sprint Boot v3.5.14`

## Dependencias
- `org.codehaus.janino`: Permite usar variables en logback.xml
- `org.projectlombok`: Se usa para getter, setter y constructor de los dto

---
## Endpoints:
### HelloController
- `GET - /hello?name=Julio`
- `GET - /warn?usuario=jpotestad`
- `GET - /greet-warn-annotation`
- `GET - /error`
- `GET - /greet-debug-annotation?name=Gemini`


---
## Versionamiento
- v1.0.0: Se agrega ApiResponseDTO y Meta para la respuesta y se reduce logback a solo Console
- v1.0.2: Se agregan más endpoint para los niveles de log warm, error y debug