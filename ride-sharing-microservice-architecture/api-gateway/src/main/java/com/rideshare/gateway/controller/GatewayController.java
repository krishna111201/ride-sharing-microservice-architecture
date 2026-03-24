package com.rideshare.gateway.controller;

import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/api")
public class GatewayController {

    private final RestTemplate restTemplate;

    @Value("${rider.service.url}")
    private String riderServiceUrl;

    @Value("${driver.service.url}")
    private String driverServiceUrl;

    @Value("${trip.service.url}")
    private String tripServiceUrl;

    public GatewayController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "API Gateway is running");
    }

    @PostMapping("/riders")
    public ResponseEntity<String> createRider(@RequestBody Map<String, Object> payload) {
        return forwardPost(riderServiceUrl + "/riders", payload);
    }

    @GetMapping("/riders")
    public ResponseEntity<String> getRiders() {
        return new ResponseEntity<>(restTemplate.getForObject(riderServiceUrl + "/riders", String.class), HttpStatus.OK);
    }

    @PostMapping("/drivers")
    public ResponseEntity<String> createDriver(@RequestBody Map<String, Object> payload) {
        return forwardPost(driverServiceUrl + "/drivers", payload);
    }

    @GetMapping("/drivers")
    public ResponseEntity<String> getDrivers() {
        return new ResponseEntity<>(restTemplate.getForObject(driverServiceUrl + "/drivers", String.class), HttpStatus.OK);
    }

    @PostMapping("/trips/request")
    public ResponseEntity<String> requestTrip(@RequestBody Map<String, Object> payload) {
        return forwardPost(tripServiceUrl + "/trips/request", payload);
    }

    @GetMapping("/trips")
    public ResponseEntity<String> getTrips() {
        return new ResponseEntity<>(restTemplate.getForObject(tripServiceUrl + "/trips", String.class), HttpStatus.OK);
    }

    private ResponseEntity<String> forwardPost(String url, Map<String, Object> payload) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, Object>> request = new HttpEntity<>(payload, headers);
        return restTemplate.postForEntity(url, request, String.class);
    }
}
