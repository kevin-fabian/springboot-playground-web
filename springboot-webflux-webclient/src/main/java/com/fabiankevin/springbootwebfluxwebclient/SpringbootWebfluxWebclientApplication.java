package com.fabiankevin.springbootwebfluxwebclient;

import io.netty.channel.ChannelOption;
import io.netty.handler.timeout.ReadTimeoutHandler;
import io.netty.handler.timeout.WriteTimeoutHandler;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.reactive.ReactorClientHttpConnector;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import reactor.core.publisher.Mono;
import reactor.netty.Connection;
import reactor.netty.http.client.HttpClient;
import reactor.netty.http.client.HttpClientRequest;
import reactor.netty.http.client.HttpClientResponse;

import java.time.Duration;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;


@SpringBootApplication
public class SpringbootWebfluxWebclientApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootWebfluxWebclientApplication.class, args);
	}


	@Bean
	CommandLineRunner commandLineRunner(){
		return args -> {
			Duration timeout = Duration.ofMinutes(1);


			HttpClient httpClient = HttpClient.create()
					.option(ChannelOption.CONNECT_TIMEOUT_MILLIS, 5000)
					.responseTimeout(Duration.ofMillis(5000))
					.doOnRequestError((httpClientRequest, throwable) -> {
//						System.out.println(throwable.getMessage());
//						System.out.println(throwable.getClass());
//						System.out.println("doOnRequestError");
//						httpClientRequest.
//						throw new RuntimeException("connection refused");
					})
					.doOnConnected(conn ->
							conn.addHandlerLast(new ReadTimeoutHandler(5000, TimeUnit.MILLISECONDS))
									.addHandlerLast(new WriteTimeoutHandler(5000, TimeUnit.MILLISECONDS)));

			WebClient webClient = WebClient.builder()
					.clientConnector(new ReactorClientHttpConnector(httpClient))
					.defaultStatusHandler(httpStatusCode -> {
						System.out.println("http code " + httpStatusCode);
						return httpStatusCode.isError();
					}, clientResponse -> {
//						System.out.println(clientResponse.body(Body));
						System.err.println("on error");
//						System.out.println("On error "+clientResponse.releaseBody());
						return Mono.just(new RuntimeException("sample error"));
					})

//					.default
//					.defaultCookie("cookieKey", "cookieValue")
					.defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
//					.defaultUriVariables(Collections.singletonMap("url", "http://localhost:8080"))
					.build();
			HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory
					.builder(WebClientAdapter.forClient(webClient))
					.build();
			HelloWorldClient helloWorldClient = httpServiceProxyFactory.createClient(HelloWorldClient.class);

			try {
				helloWorldClient.getHello();
			} catch (Exception e) {
				System.out.println("err");
				System.err.println("err "+e.getMessage() + " " +e.getClass().getName());
			}

		};
	}
}
