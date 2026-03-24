package com.rideshare.trip.controller;

import com.rideshare.trip.dto.TripRequest;
import com.rideshare.trip.model.Trip;
import com.rideshare.trip.service.TripOrchestrationService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/trips")
public class TripController {

    private final TripOrchestrationService tripOrchestrationService;

    public TripController(TripOrchestrationService tripOrchestrationService) {
        this.tripOrchestrationService = tripOrchestrationService;
    }

    @PostMapping("/request")
    public ResponseEntity<Trip> requestTrip(@Valid @RequestBody TripRequest request) {
        return ResponseEntity.ok(tripOrchestrationService.requestTrip(request));
    }

    @GetMapping
    public ResponseEntity<List<Trip>> getTrips() {
        return ResponseEntity.ok(tripOrchestrationService.getTrips());
    }
}
