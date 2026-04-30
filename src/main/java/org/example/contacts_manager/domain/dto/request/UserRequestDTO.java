package org.example.contacts_manager.domain.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record UserRequestDTO(
        @NotBlank String firstName,
        @NotBlank String lastName,

        @NotBlank
        @Size(min = 6, max = 15)
        @Pattern(regexp = "^[0-9]+$", message = "El número solo debe contener dígitos")
        String number,

        @NotBlank@Email String email,
        @NotBlank String password
) {
}
