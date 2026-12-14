package com.icemelid.webflux.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import reactor.core.publisher.Mono;

import java.time.Duration;

@RestController
public class ControllerWebFlux {

    @GetMapping("/api/hello")
    public Mono<String> hello() {

        return Mono.delay(Duration.ofSeconds(2))
                .map(ignored -> "Hello from Spring WebFlux!");
    }
}