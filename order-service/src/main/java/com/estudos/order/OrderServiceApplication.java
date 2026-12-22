package com.estudos.order;

import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class OrderServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderServiceApplication.class, args);
    }

    @GetMapping("/orders")
    public List<Map<String, Object>> list() {
        return List.of(
                Map.of("id", 100, "userId", 1, "item", "Notebook"),
                Map.of("id", 101, "userId", 2, "item", "Mouse"));
    }
}
