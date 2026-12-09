package com.riderent.controller;

import com.riderent.dto.BookingDtos.*;
import com.riderent.exception.ApiException;
import com.riderent.security.UserPrincipal;
import com.riderent.service.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public ResponseEntity<CreateBookingResponse> createBooking(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody CreateBookingRequest request
    ) {
        String userId = principal != null ? principal.getId() : null;
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(bookingService.createBooking(userId, request));
    }

    @GetMapping({"", "/my"})
    public ResponseEntity<List<BookingDto>> getMyBookings(@AuthenticationPrincipal UserPrincipal principal) {
        return ResponseEntity.ok(bookingService.getBookingsForUser(principal.getId()));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<BookingDto>> getUserBookings(
            @PathVariable String userId,
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        if (!principal.getId().equals(userId) && !"ADMIN".equalsIgnoreCase(principal.getRole())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Access denied");
        }
        return ResponseEntity.ok(bookingService.getBookingsForUser(userId));
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<BookingDto> cancelBooking(
            @PathVariable String id,
            @AuthenticationPrincipal UserPrincipal principal
    ) {
        return ResponseEntity.ok(bookingService.cancelBooking(id, principal.getId()));
    }
}
