package com.rideshare.trip.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class TripRequest {
    @NotNull
    private Long riderId;

    @NotBlank
    private String pickup;

    @NotBlank
    private String dropoff;

    public Long getRiderId() { return riderId; }
    public String getPickup() { return pickup; }
    public String getDropoff() { return dropoff; }

    public void setRiderId(Long riderId) { this.riderId = riderId; }
    public void setPickup(String pickup) { this.pickup = pickup; }
    public void setDropoff(String dropoff) { this.dropoff = dropoff; }
}
