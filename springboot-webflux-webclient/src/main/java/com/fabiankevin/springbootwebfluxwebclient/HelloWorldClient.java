package com.fabiankevin.springbootwebfluxwebclient;

import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

@HttpExchange(url = "http://localhost:9999")
public interface HelloWorldClient {

    @GetExchange
    String getHello();
}
