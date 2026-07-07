package com.github.jjpotestad.demo.dto;

import java.time.LocalDateTime;

import org.slf4j.MDC;
import org.springframework.http.HttpStatus;


@lombok.Getter
@lombok.Setter
public class Meta {

    private String transactionID;

    private int statusCode;

    private String timestamp;

    public Meta(HttpStatus statusCode) {
        this.transactionID = MDC.get("transactionId");
        this.statusCode = statusCode.value();
        this.timestamp = LocalDateTime.now().toString();
    }
}
