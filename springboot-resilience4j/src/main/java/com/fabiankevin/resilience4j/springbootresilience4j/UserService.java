package com.fabiankevin.resilience4j.springbootresilience4j;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @CircuitBreaker(name = "CircuitBreakerService")
    public String getUser(String id) {
        if("2".equalsIgnoreCase(id) ) {
            throw new RuntimeException("Invalid id");
        }
        return "user1";
    }
}
