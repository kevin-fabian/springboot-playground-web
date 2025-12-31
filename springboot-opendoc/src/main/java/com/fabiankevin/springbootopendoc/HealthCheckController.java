package com.fabiankevin.springbootopendoc;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("v1/health")
public class HealthCheckController {


    @Operation(summary = "Health check API")
    @GetMapping("/status")
    public String status(){
        return "OK";
    }
}
