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
public class DriverDto {
    private String id;

    @JsonProperty("_id")
    private String mongoId;

    private String name;
    private String phone;
    private Integer experienceYears;
    private Double rating;
    private List<String> languages;
    private String specialty;
    private String licenseNumber;
    private Integer pricePerDay;
    private String city;
    private String imageUrl;
    private Boolean available;
}
