package com.riderent.repository;

import com.riderent.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, String> {

    List<Vehicle> findByCategoryIgnoreCase(String category);

    @Query("""
        SELECT v FROM Vehicle v
        WHERE (:category IS NULL OR LOWER(v.category) = LOWER(:category))
          AND (:search IS NULL OR LOWER(v.name) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(v.model) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(v.city) LIKE LOWER(CONCAT('%', :search, '%'))
               OR LOWER(v.description) LIKE LOWER(CONCAT('%', :search, '%')))
        """)
    List<Vehicle> searchVehicles(@Param("category") String category, @Param("search") String search);
}
