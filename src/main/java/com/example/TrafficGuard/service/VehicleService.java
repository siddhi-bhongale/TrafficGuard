package com.example.TrafficGuard.service;

import com.example.TrafficGuard.model.Vehicle;
import com.example.TrafficGuard.repository.VehicleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VehicleService {

    @Autowired
    private VehicleRepository repository;

    public int calculateFine(double speed) {
        if (speed <= 60) return 0;
        else if (speed <= 80) return 500;
        else return 1000;
    }

    public Vehicle addVehicle(Vehicle vehicle) {
        vehicle.setFine(calculateFine(vehicle.getSpeed()));
        return repository.save(vehicle);
    }

    public List<Vehicle> getAllVehicles() {
        return repository.findAll();
    }
}