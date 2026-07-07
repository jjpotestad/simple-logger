package com.github.jjpotestad.demo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.github.jjpotestad.demo.dto.ApiResponseDTO;
import com.github.jjpotestad.demo.dto.Meta;

@RestController
public class HelloController {
    private final HelloService helloService;

    public HelloController(HelloService helloService) { this.helloService = helloService; }
    
    @GetMapping("/hello")
    public ApiResponseDTO<String> hello(@RequestParam(defaultValue = "mundo") String name) {
        Meta responseMeta = new Meta(HttpStatus.OK);
        return new ApiResponseDTO<>(responseMeta, helloService.greet(name));
    }

    @GetMapping("/warn")
    public ApiResponseDTO<String> warn(@RequestParam(defaultValue = "usuario") String name) {
        Meta responseMeta = new Meta(HttpStatus.OK);
        return new ApiResponseDTO<>(responseMeta, helloService.warnUser(name));
    }

    @GetMapping("/error")
    public ApiResponseDTO<String> error(@RequestParam(defaultValue = "problema") String name) {
        try {
            String errorMessage = helloService.causeError(name);
            Meta responseMeta = new Meta(HttpStatus.INTERNAL_SERVER_ERROR);
            return new ApiResponseDTO<>(responseMeta, errorMessage);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error al procesar la solicitud", e);
        }
    }
    @GetMapping("/greet-warn-annotation")
    public ApiResponseDTO<String> greetWithWarnAnnotation(@RequestParam(defaultValue = "anotado") String name) {
        Meta responseMeta = new Meta(HttpStatus.OK);
        return new ApiResponseDTO<>(responseMeta, helloService.greetWithWarnAnnotation(name));
    }

    @GetMapping("/greet-debug-annotation")
    public ApiResponseDTO<String> greetWithDebugAnnotation(@RequestParam(defaultValue = "depuracion") String name) {
        Meta responseMeta = new Meta(HttpStatus.OK);
        return new ApiResponseDTO<>(responseMeta, helloService.greetWithDebugAnnotation(name));
    }
}
