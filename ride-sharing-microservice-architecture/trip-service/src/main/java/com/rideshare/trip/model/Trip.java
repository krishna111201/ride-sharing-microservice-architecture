package com.rideshare.trip.model;

import jakarta.persistence.*;

@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long riderId;
    private Long driverId;
    private String pickup;
    private String dropoff;
    private String status;

    public Trip() {}

    public Trip(Long riderId, Long driverId, String pickup, String dropoff, String status) {
        this.riderId = riderId;
        this.driverId = driverId;
        this.pickup = pickup;
        this.dropoff = dropoff;
        this.status = status;
    }

    public Long getId() { return id; }
    public Long getRiderId() { return riderId; }
    public Long getDriverId() { return driverId; }
    public String getPickup() { return pickup; }
    public String getDropoff() { return dropoff; }
    public String getStatus() { return status; }

    public void setId(Long id) { this.id = id; }
    public void setRiderId(Long riderId) { this.riderId = riderId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    public void setPickup(String pickup) { this.pickup = pickup; }
    public void setDropoff(String dropoff) { this.dropoff = dropoff; }
    public void setStatus(String status) { this.status = status; }
}
