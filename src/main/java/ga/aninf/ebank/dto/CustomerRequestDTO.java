package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.Gender;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CustomerRequestDTO(
        @Size(max = 250, message = "Firstname must be between 0 and 50 characters")
        String firstname,

        @NotBlank(message = "Lastname is required")
        @Size(min = 1, max = 250, message = "Lastname must be between 1 and 50 characters")
        String lastname,

        @NotNull(message = "Date of birth is required")
        @Past(message = "Date of birth must be in the past")
        LocalDate dateOfBirth,

        @NotBlank(message = "Place of birth is required")
        @Size(min = 1, max = 100, message = "Place of birth must be between 1 and 100 characters")
        String placeOfBirth,

        @NotBlank(message = "Nationality is required")
        @Size(min = 2, max = 50, message = "Nationality must be between 2 and 50 characters")
        String nationality,

        @NotBlank(message = "Email is required")
        @Email(message = "Email should be valid")
        @Size(max = 100, message = "Email must not exceed 100 characters")
        String email,

        @NotNull(message = "Gender is required")
        Gender gender
) {

}
