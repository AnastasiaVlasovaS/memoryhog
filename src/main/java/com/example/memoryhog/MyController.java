package com.example.memoryhog;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestController
public class MyController {

    private final Counter requestCounter;

    public MyController(MeterRegistry registry) {
        this.requestCounter = Counter.builder("custom.request.count")
                .description("Количество вызовов методов контроллера")
                .register(registry);
    }

    @GetMapping("/ok")
    public String ok() {
        requestCounter.increment();
        return "OK";
    }

    @GetMapping("/notfound")
    public String notFound() {
        requestCounter.increment();
        throw new ResourceNotFoundException();
    }

    @GetMapping("/error")
    public String error() {
        requestCounter.increment();
        throw new RuntimeException("Ошибка");
    }
}
