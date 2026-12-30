package com.kanha.coldtrack;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import java.util.List;


@RestController
@RequestMapping("/api/readings")
public class ReadingController {
private final ReadingService service;

public ReadingController(ReadingService service){
    this.service=service;
}

@PostMapping
    public ResponseEntity<Reading>add(@Valid @RequestBody ReadingRequest request){
    Reading saved = service.addReading(request.zone(), request.temperatureC());
    return ResponseEntity.status(HttpStatus.CREATED).body(saved);
}
    @GetMapping
    public List<Reading> recent(@RequestParam Zone zone,
                                @RequestParam(defaultValue = "60") int minutes) {
        return service.recentReadings(zone, minutes);
    }
}
