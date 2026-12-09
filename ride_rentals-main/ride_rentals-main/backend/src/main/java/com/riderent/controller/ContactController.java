package com.riderent.controller;

import com.riderent.dto.ContactDtos.ContactRequest;
import com.riderent.dto.ContactDtos.ContactResponse;
import com.riderent.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@RequiredArgsConstructor
public class ContactController {

    private final ContactService contactService;

    @PostMapping
    public ResponseEntity<ContactResponse> submitContact(@Valid @RequestBody ContactRequest request) {
        return ResponseEntity.ok(contactService.saveContactMessage(request));
    }
}
