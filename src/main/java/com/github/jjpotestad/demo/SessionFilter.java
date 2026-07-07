package com.github.jjpotestad.demo;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Optional;
import java.util.UUID;

@Component
public class SessionFilter extends OncePerRequestFilter {

    public static final String HEADER_TRANSACTION_ID = "X-Transaction-Id";
    public static final String HEADER_USER_ID  = "X-User-Id";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
                                    throws ServletException, IOException {

        try {
            String transactionId = Optional.ofNullable(request.getHeader(HEADER_TRANSACTION_ID))
                                           .orElse(UUID.randomUUID().toString());
            MDC.put("transactionId", transactionId);
            response.setHeader(HEADER_TRANSACTION_ID, transactionId);

            String userId = request.getHeader(HEADER_USER_ID);
            if (userId != null) {
                MDC.put("userId", userId);
            }

            filterChain.doFilter(request, response);
        } finally {
            MDC.clear();
        }
    }
}
