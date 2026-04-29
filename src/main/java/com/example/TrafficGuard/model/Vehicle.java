package com.example.TrafficGuard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "trafficguard_vehicle")  // ✅ Updated table name
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String vehicleNumber;
    private String vehicleType;
    private double speed;
    private int fine;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    public Vehicle() {}

    public Long getId() { return id; }

    public String getVehicleNumber() { return vehicleNumber; }
    public void setVehicleNumber(String v) { this.vehicleNumber = v; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String v) { this.vehicleType = v; }

    public double getSpeed() { return speed; }
    public void setSpeed(double speed) { this.speed = speed; }

    public int getFine() { return fine; }
    public void setFine(int fine) { this.fine = fine; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}