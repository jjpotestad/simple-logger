package io.github.jpotestad.demo;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import io.github.jpotestad.demo.dto.ApiResponseDTO;
import io.github.jpotestad.demo.dto.Meta;

@RestController
public class HelloController {
    private final HelloService helloService;

    public HelloController(HelloService helloService) { this.helloService = helloService; }
    
    @GetMapping("/hello")
    public ApiResponseDTO<String> hello(@RequestParam(defaultValue = "mundo") String name) {
        Meta responseMeta = new Meta(HttpStatus.OK);
        return new ApiResponseDTO<>(responseMeta, helloService.greet(name));
    }
}
