package com.example.TrafficGuard.controller;

import com.example.TrafficGuard.model.Vehicle;
import com.example.TrafficGuard.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/vehicles")
public class VehicleController {

    @Autowired
    private VehicleService service;

    // ✅ Add Vehicle API
    @PostMapping("/add")
    public Vehicle addVehicle(@RequestBody Vehicle vehicle) {
        return service.addVehicle(vehicle);
    }

    // ✅ Get All Vehicles API
    @GetMapping("/all")
    public List<Vehicle> getVehicles() {
        return service.getAllVehicles();
    }
}
