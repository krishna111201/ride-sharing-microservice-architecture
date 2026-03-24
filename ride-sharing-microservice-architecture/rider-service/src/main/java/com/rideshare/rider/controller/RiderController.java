package com.rideshare.rider.controller;

import com.rideshare.rider.model.Rider;
import com.rideshare.rider.repository.RiderRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/riders")
public class RiderController {
    private final RiderRepository riderRepository;

    public RiderController(RiderRepository riderRepository) {
        this.riderRepository = riderRepository;
    }

    @PostMapping
    public ResponseEntity<Rider> createRider(@RequestBody Rider rider) {
        return ResponseEntity.ok(riderRepository.save(rider));
    }

    @GetMapping
    public ResponseEntity<List<Rider>> getRiders() {
        return ResponseEntity.ok(riderRepository.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Rider> getRider(@PathVariable Long id) {
        Optional<Rider> rider = riderRepository.findById(id);
        return rider.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
