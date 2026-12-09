package com.riderent.service;

import com.riderent.dto.AuthDtos.UserDto;
import com.riderent.dto.BookingDtos.BookingDto;
import com.riderent.dto.DriverDto;
import com.riderent.dto.VehicleDto;
import com.riderent.entity.Booking;
import com.riderent.entity.Driver;
import com.riderent.entity.User;
import com.riderent.entity.Vehicle;

public final class DtoMapper {

    private DtoMapper() {
    }

    public static UserDto toUserDto(User user) {
        if (user == null) {
            return null;
        }
        return UserDto.builder()
                .id(user.getId())
                .mongoId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .name(user.getFullName())
                .phone(user.getPhone())
                .role(user.getRole())
                .createdAt(user.getCreatedAt())
                .build();
    }

    public static VehicleDto toVehicleDto(Vehicle v) {
        if (v == null) {
            return null;
        }
        return VehicleDto.builder()
                .id(v.getId())
                .mongoId(v.getId())
                .name(v.getName())
                .category(v.getCategory())
                .model(v.getModel())
                .year(v.getYear())
                .pricePerDay(v.getPricePerDay())
                .transmission(v.getTransmission())
                .fuelType(v.getFuelType())
                .seats(v.getSeats())
                .city(v.getCity())
                .description(v.getDescription())
                .features(v.getFeatures())
                .imageUrl(v.getImageUrl())
                .driverAvailable(v.getDriverAvailable())
                .driverCostPerDay(v.getDriverCostPerDay())
                .available(v.getAvailable())
                .build();
    }

    public static DriverDto toDriverDto(Driver d) {
        if (d == null) {
            return null;
        }
        return DriverDto.builder()
                .id(d.getId())
                .mongoId(d.getId())
                .name(d.getName())
                .phone(d.getPhone())
                .experienceYears(d.getExperienceYears())
                .rating(d.getRating())
                .languages(d.getLanguages())
                .specialty(d.getSpecialty())
                .licenseNumber(d.getLicenseNumber())
                .pricePerDay(d.getPricePerDay())
                .city(d.getCity())
                .imageUrl(d.getImageUrl())
                .available(d.getAvailable())
                .build();
    }

    public static BookingDto toBookingDto(Booking b) {
        if (b == null) {
            return null;
        }
        return BookingDto.builder()
                .id(b.getId())
                .mongoId(b.getId())
                .userId(b.getUser() != null ? b.getUser().getId() : null)
                .vehicleId(toVehicleDto(b.getVehicle()))
                .driverId(toDriverDto(b.getDriver()))
                .startDate(b.getStartDate())
                .endDate(b.getEndDate())
                .totalDays(b.getTotalDays())
                .withDriver(b.getWithDriver())
                .pickupLocation(b.getPickupLocation())
                .vehicleCost(b.getVehicleCost())
                .driverCost(b.getDriverCost())
                .totalAmount(b.getTotalAmount())
                .totalPrice(b.getTotalAmount())
                .totalCost(b.getTotalAmount())
                .status(b.getStatus())
                .createdAt(b.getCreatedAt())
                .build();
    }
}
