package com.riderent.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

public class AuthDtos {

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class RegisterRequest {
        @NotBlank(message = "Username is required")
        private String username;

        @NotBlank(message = "Email is required")
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        private String fullName;
        private String name;
        private String phone;

        public String resolvedFullName() {
            if (fullName != null && !fullName.isBlank()) {
                return fullName.trim();
            }
            if (name != null && !name.isBlank()) {
                return name.trim();
            }
            return username != null ? username.trim() : "";
        }
    }

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LoginRequest {
        private String username;
        private String email;

        @NotBlank(message = "Password is required")
        private String password;

        public String resolvedIdentifier() {
            if (username != null && !username.isBlank()) {
                return username.trim();
            }
            if (email != null && !email.isBlank()) {
                return email.trim();
            }
            return "";
        }
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class UserDto {
        private String id;

        @JsonProperty("_id")
        private String mongoId;

        private String username;
        private String email;
        private String fullName;
        private String name;
        private String phone;
        private String role;
        private LocalDateTime createdAt;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class AuthResponse {
        private String message;
        private String token;
        private UserDto user;
    }
}
