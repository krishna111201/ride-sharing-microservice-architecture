package com.rideshare.trip.service;

import com.rideshare.trip.dto.TripRequest;
import com.rideshare.trip.model.Trip;
import com.rideshare.trip.repository.TripRepository;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TripOrchestrationService {

    private final TripRepository tripRepository;
    private final RestTemplate restTemplate;

    @Value("${driver.service.url}")
    private String driverServiceUrl;

    @Value("${rider.service.url}")
    private String riderServiceUrl;

    public TripOrchestrationService(TripRepository tripRepository, RestTemplate restTemplate) {
        this.tripRepository = tripRepository;
        this.restTemplate = restTemplate;
    }

    public Trip requestTrip(TripRequest request) {
        Object rider = restTemplate.getForObject(riderServiceUrl + "/riders/" + request.getRiderId(), Object.class);
        if (rider == null) {
            throw new IllegalStateException("Rider not found");
        }

        List<Map<String, Object>> drivers = Arrays.asList(
                restTemplate.getForObject(driverServiceUrl + "/drivers/available", Map[].class)
        );
        if (drivers.isEmpty()) {
            throw new IllegalStateException("No available drivers");
        }

        Long driverId = ((Number) drivers.get(0).get("id")).longValue();

        restTemplate.put(driverServiceUrl + "/drivers/" + driverId + "/availability?available=false", null);

        Trip trip = new Trip(request.getRiderId(), driverId, request.getPickup(), request.getDropoff(), "REQUESTED");
        return tripRepository.save(trip);
    }

    public List<Trip> getTrips() {
        return tripRepository.findAll();
    }
}
