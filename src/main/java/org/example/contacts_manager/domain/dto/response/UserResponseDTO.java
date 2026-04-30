package org.example.contacts_manager.domain.dto.response;

import java.time.LocalDateTime;

public record UserResponseDTO(
        Long id,
        String firstName,
        String lastName,
        String number,
        String email,
        LocalDateTime createdAt
) {
}
