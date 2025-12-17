package com.bus.busservice.controller;

import com.bus.busservice.dto.BusRequest;
import com.bus.busservice.dto.BusResponse;
import com.bus.busservice.model.Bus;
import com.bus.busservice.service.BusService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/buses")
public class BusController {

    private static final Logger log =
            LoggerFactory.getLogger(BusController.class);

    private final BusService service;

    public BusController(BusService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Bus> create(@RequestBody BusRequest request) {
        log.info("POST /api/buses");
        return ResponseEntity.ok(service.createBus(request));
    }

    @GetMapping
    public ResponseEntity<List<Bus>> getAll() {
        log.info("GET /api/buses");
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/search")
    public ResponseEntity<List<BusResponse>> search(
            @RequestParam String source,
            @RequestParam String destination) {

        log.info("GET /api/buses/search");
        return ResponseEntity.ok(service.search(source, destination));
    }

    // 🗑 DELETE BUS
    @DeleteMapping("/{busId}")
    public ResponseEntity<Void> delete(@PathVariable String busId) {
        service.deleteBus(busId);
        return ResponseEntity.noContent().build();
    }
}
