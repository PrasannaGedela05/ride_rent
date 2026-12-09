package com.riderent.service;

import com.riderent.dto.BookingDtos.*;
import com.riderent.entity.Booking;
import com.riderent.entity.Driver;
import com.riderent.entity.User;
import com.riderent.entity.Vehicle;
import com.riderent.exception.ApiException;
import com.riderent.repository.BookingRepository;
import com.riderent.repository.DriverRepository;
import com.riderent.repository.UserRepository;
import com.riderent.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    @Transactional
    public CreateBookingResponse createBooking(String authenticatedUserId, CreateBookingRequest request) {
        String targetUserId = (authenticatedUserId != null && !authenticatedUserId.isBlank())
                ? authenticatedUserId
                : request.getUserId();

        if (targetUserId == null || targetUserId.isBlank()) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Missing required fields: userId");
        }

        User user = userRepository.findById(targetUserId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "User not found"));

        Vehicle vehicle = vehicleRepository.findById(request.getVehicleId())
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Vehicle not found"));

        LocalDateTime start = parseFlexibleDate(request.getStartDate(), "startDate");
        LocalDateTime end = parseFlexibleDate(request.getEndDate(), "endDate");

        if (end.isBefore(start)) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "endDate must be same or after startDate");
        }

        long rawDays = ChronoUnit.DAYS.between(start.toLocalDate(), end.toLocalDate());
        int totalDays = (int) Math.max(1, rawDays);

        Driver driver = null;
        if (request.getDriverId() != null && !request.getDriverId().isBlank()) {
            driver = driverRepository.findById(request.getDriverId())
                    .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Driver not found"));
        }

        boolean withDriver = Boolean.TRUE.equals(request.getWithDriver()) || driver != null;
        if (withDriver && Boolean.FALSE.equals(vehicle.getDriverAvailable())) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Driver option is not available for this vehicle");
        }

        int vehicleCost = vehicle.getPricePerDay() * totalDays;
        int driverCost = 0;
        if (driver != null) {
            driverCost = driver.getPricePerDay() * totalDays;
        } else if (withDriver) {
            driverCost = vehicle.getDriverCostPerDay() * totalDays;
        }
        int calculatedTotal = vehicleCost + driverCost;

        Booking booking = Booking.builder()
                .user(user)
                .vehicle(vehicle)
                .driver(driver)
                .startDate(start)
                .endDate(end)
                .totalDays(totalDays)
                .withDriver(withDriver)
                .pickupLocation(request.getPickupLocation() != null ? request.getPickupLocation() : vehicle.getCity())
                .vehicleCost(vehicleCost)
                .driverCost(driverCost)
                .totalAmount(calculatedTotal)
                .status("confirmed")
                .build();

        Booking saved = bookingRepository.save(booking);

        return CreateBookingResponse.builder()
                .ok(true)
                .bookingId(saved.getId())
                .booking(DtoMapper.toBookingDto(saved))
                .build();
    }

    @Transactional(readOnly = true)
    public List<BookingDto> getBookingsForUser(String userId) {
        return bookingRepository.findByUserIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(DtoMapper::toBookingDto)
                .toList();
    }

    @Transactional
    public BookingDto cancelBooking(String bookingId, String currentUserId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ApiException(HttpStatus.NOT_FOUND, "Booking not found"));

        if (!booking.getUser().getId().equals(currentUserId)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "You are not authorized to cancel this booking");
        }

        if ("cancelled".equalsIgnoreCase(booking.getStatus())) {
            return DtoMapper.toBookingDto(booking);
        }

        booking.setStatus("cancelled");
        Booking updated = bookingRepository.save(booking);
        return DtoMapper.toBookingDto(updated);
    }

    private LocalDateTime parseFlexibleDate(String raw, String fieldName) {
        try {
            if (raw.length() == 10) {
                return LocalDate.parse(raw).atStartOfDay();
            }
            if (raw.endsWith("Z") || raw.contains("+")) {
                return LocalDateTime.ofInstant(Instant.parse(raw), ZoneOffset.UTC);
            }
            return LocalDateTime.parse(raw);
        } catch (Exception ex) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "Invalid date format for " + fieldName);
        }
    }
}
