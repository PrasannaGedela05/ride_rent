package com.riderent.controller;

import com.riderent.dto.DriverDto;
import com.riderent.dto.VehicleDto;
import com.riderent.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;

    @GetMapping("/vehicles")
    public ResponseEntity<List<VehicleDto>> listVehicles(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String search
    ) {
        return ResponseEntity.ok(vehicleService.getVehicles(category, search));
    }

    @GetMapping("/vehicles/category/{category}")
    public ResponseEntity<List<VehicleDto>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(vehicleService.getVehiclesByCategory(category));
    }

    @GetMapping("/vehicle/{id}")
    public ResponseEntity<VehicleDto> getSingleVehicle(@PathVariable String id) {
        return ResponseEntity.ok(vehicleService.getVehicleById(id));
    }

    @GetMapping("/vehicles/{param}")
    public ResponseEntity<?> getVehiclesByCategoryOrId(@PathVariable String param) {
        if (vehicleService.isKnownCategory(param)) {
            return ResponseEntity.ok(vehicleService.getVehiclesByCategory(param));
        }
        return ResponseEntity.ok(vehicleService.getVehicleById(param));
    }

    @GetMapping("/drivers")
    public ResponseEntity<List<DriverDto>> listDrivers(@RequestParam(required = false) String city) {
        return ResponseEntity.ok(vehicleService.getDrivers(city));
    }
}
