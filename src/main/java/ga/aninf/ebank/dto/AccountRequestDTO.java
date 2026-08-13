package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.Currency;
import jakarta.validation.constraints.*;

import java.util.UUID;

public record AccountRequestDTO(
        @NotNull(message = "Currency is required")
        Currency currency,

        @NotNull(message = "Customer's id is required")
        UUID customerId) {
}
