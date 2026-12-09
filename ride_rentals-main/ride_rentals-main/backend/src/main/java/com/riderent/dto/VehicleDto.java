package com.riderent.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehicleDto {
    private String id;

    @JsonProperty("_id")
    private String mongoId;

    private String name;
    private String category;
    private String model;
    private Integer year;
    private Integer pricePerDay;
    private String transmission;
    private String fuelType;
    private Integer seats;
    private String city;
    private String description;
    private List<String> features;
    private String imageUrl;
    private Boolean driverAvailable;
    private Integer driverCostPerDay;
    private Boolean available;
}
