package com.estudos.user;

import java.util.List;
import java.util.Map;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class UserServiceApplication {

    private static final List<Map<String, Object>> USERS = List.of(
            Map.of("id", 1, "name", "Ana"),
            Map.of("id", 2, "name", "Bruno"));

    public static void main(String[] args) {
        SpringApplication.run(UserServiceApplication.class, args);
    }

    @GetMapping("/users")
    public List<Map<String, Object>> list() {
        return USERS;
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<Map<String, Object>> get(@PathVariable int id) {
        return USERS.stream()
                .filter(u -> u.get("id").equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
