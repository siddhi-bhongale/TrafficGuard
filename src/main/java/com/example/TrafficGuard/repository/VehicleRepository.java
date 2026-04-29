package com.example.TrafficGuard.repository;

import com.example.TrafficGuard.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
}