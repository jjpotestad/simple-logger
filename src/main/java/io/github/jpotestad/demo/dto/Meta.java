package io.github.jpotestad.demo.dto;

import java.time.LocalDateTime;

import org.slf4j.MDC;
import org.springframework.http.HttpStatus;

/**
 * Meta
 */
public class Meta {

    private String transactionID;

    private int statusCode;

    private String timestamp;

    public Meta(HttpStatus statusCode) {
        this.transactionID = MDC.get("transactionId");
        this.statusCode = statusCode.value();
        this.timestamp = LocalDateTime.now().toString();
    }

    public String getTransactionID() {
        return transactionID;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getTimestamp() {
        return timestamp;
    }
}
