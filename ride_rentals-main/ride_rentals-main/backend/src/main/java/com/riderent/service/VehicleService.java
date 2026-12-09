package com.riderent.service;

import com.riderent.dto.DriverDto;
import com.riderent.dto.VehicleDto;
import com.riderent.entity.Driver;
import com.riderent.entity.Vehicle;
import com.riderent.exception.ApiException;
import com.riderent.repository.DriverRepository;
import com.riderent.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private static final Map<String, String> CATEGORY_ALIASES = Map.ofEntries(
            Map.entry("car", "car"),
            Map.entry("cars", "car"),
            Map.entry("bike", "bike"),
            Map.entry("bikes", "bike"),
            Map.entry("truck", "truck"),
            Map.entry("trucks", "truck"),
            Map.entry("bus", "bus"),
            Map.entry("buses", "bus"),
            Map.entry("bicycle", "bicycle"),
            Map.entry("bicycles", "bicycle")
    );

    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    public boolean isKnownCategory(String value) {
        if (value == null) {
            return false;
        }
        return CATEGORY_ALIASES.containsKey(value.trim().toLowerCase());
    }

    public String normalizeCategory(String category) {
        if (category == null || category.isBlank()) {
            return null;
        }
        String key = category.trim().toLowerCase();
        return CATEGORY_ALIASES.getOrDefault(key, key);
    }

    public List<VehicleDto> getVehicles(String category, String search) {
        String normalizedCategory = normalizeCategory(category);
        String normalizedSearch = (search == null || search.isBlank()) ? null : search.trim();

        List<Vehicle> vehicles;
        if (normalizedCategory == null && normalizedSearch == null) {
            vehicles = vehicleRepository.findAll();
        } else {
            vehicles = vehicleRepository.searchVehicles(normalizedCategory, normalizedSearch);
        }

        return vehicles.stream().map(DtoMapper::toVehicleDto).toList();
    }

    public List<VehicleDto> getVehiclesByCategory(String category) {
        String normalized = normalizeCategory(category);
        List<Vehicle> vehicles = vehicleRepository.findByCategoryIgnoreCase(normalized);
        if (vehicles.isEmpty()) {
            throw new ApiException(HttpStatus.NOT_FOUND, "No " + normalized + "s found");
        }
        return vehicles.stream().map(DtoMapper::toVehicleDto).toList();
    }

    public VehicleDto getVehicleById(String id) {
        Vehicle vehicle = vehicleRepository.findById(id)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Vehicle not found"));
        return DtoMapper.toVehicleDto(vehicle);
    }

    public List<DriverDto> getDrivers(String city) {
        List<Driver> drivers = (city != null && !city.isBlank())
                ? driverRepository.findByAvailableTrueAndCityIgnoreCase(city.trim())
                : driverRepository.findByAvailableTrue();
        return drivers.stream().map(DtoMapper::toDriverDto).toList();
    }
}
