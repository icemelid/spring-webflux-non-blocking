<<<<<<< HEAD
# Spring WebFlux – Non-Blocking Example

A minimal Spring Boot application demonstrating non-blocking request processing with Spring WebFlux and Project Reactor.

## Technologies

- Java 21
- Spring Boot 3.5.7
- Spring WebFlux
- Project Reactor
- Maven

## Example

The application exposes a simple REST endpoint:

`GET /api/hello`

The endpoint uses `Mono.delay()` to simulate an asynchronous operation without blocking the request-processing thread during the delay.

## Run the application

```bash
mvn spring-boot:run
```

## Test the endpoint

Open:

`http://localhost:8080/api/hello`

Expected response:

```text
Hello from Spring WebFlux!
```

## Purpose

This project starts with a minimal example of non-blocking programming and will progressively explore:

- Spring MVC vs. Spring WebFlux
- Mono and Flux
- Non-blocking HTTP communication with WebClient
- Reactive database access with R2DBC
- Blocking vs. non-blocking operations

The goal is to understand not only how reactive programming works, but also when it makes architectural sense.
=======
# spring-webflux-non-blocking
Practical Spring Boot project exploring blocking vs. non-blocking architectures with Spring MVC and Spring WebFlux, reactive HTTP communication, R2DBC, and end-to-end non-blocking I/O.
>>>>>>> 337e349a892fe3484612d591e3ee3d18f29e7976
