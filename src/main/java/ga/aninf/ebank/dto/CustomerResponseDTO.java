package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.Gender;

import java.time.LocalDate;
import java.util.UUID;

public record CustomerResponseDTO(
        UUID id,
        String firstname,
        String lastname,
        LocalDate dateOfBirth,
        String placeOfBirth,
        String nationality,
        String email,
        Gender gender,
        UUID accountId,
        AbstractAuditResponseDTO audit) {
}
