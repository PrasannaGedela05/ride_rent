package com.riderent.repository;

import com.riderent.entity.Driver;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DriverRepository extends JpaRepository<Driver, String> {
    List<Driver> findByAvailableTrue();
    List<Driver> findByAvailableTrueAndCityIgnoreCase(String city);
}
