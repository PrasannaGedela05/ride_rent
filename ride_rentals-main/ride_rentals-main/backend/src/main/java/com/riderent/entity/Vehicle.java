package com.riderent.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vehicles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false, length = 50)
    private String category;

    @Column(length = 100)
    private String model;

    @Column(name = "model_year")
    private Integer year;

    @Column(name = "price_per_day", nullable = false)
    private Integer pricePerDay;

    @Column(length = 50)
    private String transmission;

    @Column(name = "fuel_type", length = 50)
    private String fuelType;

    private Integer seats;

    @Column(length = 100)
    private String city;

    @Column(length = 1000)
    private String description;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "vehicle_features", joinColumns = @JoinColumn(name = "vehicle_id"))
    @Column(name = "feature")
    @Builder.Default
    private List<String> features = new ArrayList<>();

    @Column(name = "image_url", nullable = false, length = 1000)
    private String imageUrl;

    @Column(name = "driver_available", nullable = false)
    @Builder.Default
    private Boolean driverAvailable = true;

    @Column(name = "driver_cost_per_day", nullable = false)
    @Builder.Default
    private Integer driverCostPerDay = 1000;

    @Column(nullable = false)
    @Builder.Default
    private Boolean available = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
