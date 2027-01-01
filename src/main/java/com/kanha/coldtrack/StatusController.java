package com.kanha.coldtrack;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/status")

public class StatusController {
    public record ZoneStatus(Zone zone, Status status) {
    }

    private final ReadingService service;

    public StatusController(ReadingService service) {
        this.service = service;
    }

    @GetMapping
    public ZoneStatus status(@RequestParam Zone zone) {
    return new ZoneStatus(zone, service.status(zone));
    }


}
