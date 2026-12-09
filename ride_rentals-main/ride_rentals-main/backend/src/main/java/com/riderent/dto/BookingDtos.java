package com.riderent.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class BookingDtos {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateBookingRequest {
        private String userId;

        @NotBlank(message = "vehicleId is required")
        private String vehicleId;

        private String driverId;
        private Boolean withDriver;
        private String pickupLocation;

        @NotBlank(message = "startDate is required")
        private String startDate;

        @NotBlank(message = "endDate is required")
        private String endDate;

        private Integer totalPrice;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BookingDto {
        private String id;

        @JsonProperty("_id")
        private String mongoId;

        private String userId;
        private VehicleDto vehicleId;
        private DriverDto driverId;
        private LocalDateTime startDate;
        private LocalDateTime endDate;
        private Integer totalDays;
        private Boolean withDriver;
        private String pickupLocation;
        private Integer vehicleCost;
        private Integer driverCost;
        private Integer totalAmount;
        private Integer totalPrice;
        private Integer totalCost;
        private String status;
        private LocalDateTime createdAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class CreateBookingResponse {
        private boolean ok;
        private String bookingId;
        private BookingDto booking;
    }
}
