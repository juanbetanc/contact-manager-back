package org.example.contacts_manager.domain.dto.response;

import java.time.LocalDateTime;

public record ContactResponseDTO(
        Long id,
        UserResponseDTO ownerUser,
        UserResponseDTO contactUser,
        String alias,
        LocalDateTime createdAt
) {
}
