package org.example.contacts_manager.domain.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ContactRequestDTO(
        @NotBlank Long ownerUserId,
        @NotBlank String contactUserNumber,
        @NotBlank String alias
) {
}
