package com.fabiankevin.resilience4j.springbootresilience4j.clients;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import static java.lang.Thread.sleep;

@Service
@RequiredArgsConstructor
public class MarsClient {
    private final RestTemplate restTemplate;

    public String getPlanetDetails() {
        return restTemplate.getForObject("/api/external", String.class);
    }

    public String callApiWithDelay(){
        String forObject = restTemplate.getForObject("/api/external", String.class);
        try {
            sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        return forObject;
    }
}