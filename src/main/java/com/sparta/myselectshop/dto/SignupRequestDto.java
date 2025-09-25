package com.sparta.myselectshop.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record SignupRequestDto(
        @NotBlank
        String username,
        @NotBlank
        String password,
        @Email
        @NotBlank
        String email,
        Boolean admin,
        String adminToken
) {
        public SignupRequestDto {
                if (admin == null) {
                        admin = false;
                }
                if (adminToken == null) {
                        adminToken = "";
                }
        }
        public boolean isAdmin() {
                return admin;
        }
}
