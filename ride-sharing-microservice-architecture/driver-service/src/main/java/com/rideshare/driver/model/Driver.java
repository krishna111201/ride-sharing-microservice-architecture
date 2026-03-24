package com.rideshare.driver.model;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String carModel;
    private Boolean available = true;

    public Driver() {}

    public Driver(String name, String carModel, Boolean available) {
        this.name = name;
        this.carModel = carModel;
        this.available = available;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getCarModel() { return carModel; }
    public Boolean getAvailable() { return available; }

    public void setId(Long id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCarModel(String carModel) { this.carModel = carModel; }
    public void setAvailable(Boolean available) { this.available = available; }
}
