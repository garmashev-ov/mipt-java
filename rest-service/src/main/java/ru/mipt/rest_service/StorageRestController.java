package ru.mipt.rest_service;

import org.springframework.http.ResponseEntity;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.web.bind.annotation.*;

@RestController
public class StorageRestController {

    private final Map<String, String> storage = new ConcurrentHashMap<>();

    @PostMapping("/put")
    public ResponseEntity<Void> put(@RequestParam String key, @RequestParam String value) {
        storage.put(key, value);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get")
    public ResponseEntity<String> get(@RequestParam String key) {
        String value = storage.get(key);
        if (value == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(value);
    }
}
