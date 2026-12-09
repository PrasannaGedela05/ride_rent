package com.riderent.service;

import com.riderent.dto.ContactDtos.ContactRequest;
import com.riderent.dto.ContactDtos.ContactResponse;
import com.riderent.entity.ContactMessage;
import com.riderent.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactMessageRepository contactMessageRepository;

    @Transactional
    public ContactResponse saveContactMessage(ContactRequest request) {
        ContactMessage message = ContactMessage.builder()
                .name(request.getName().trim())
                .email(request.getEmail().trim())
                .subject(request.getSubject().trim())
                .message(request.getMessage().trim())
                .build();

        ContactMessage saved = contactMessageRepository.save(message);

        return ContactResponse.builder()
                .success(true)
                .message("Your message has been received!")
                .id(saved.getId())
                .build();
    }
}
