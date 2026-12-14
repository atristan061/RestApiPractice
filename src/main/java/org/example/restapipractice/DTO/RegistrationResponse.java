package org.example.restapipractice.DTO;

import java.time.LocalDateTime;

public record RegistrationResponse(String userName, String emailAddress, LocalDateTime createdAt, Long registrationId) {
}
