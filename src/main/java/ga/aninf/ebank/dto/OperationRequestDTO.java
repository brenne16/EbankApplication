package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.Currency;
import ga.aninf.ebank.enums.OperationType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.util.UUID;

public record OperationRequestDTO(
        @NotNull(message = "Account ID is required")
        UUID accountId,

        @NotNull(message = "Currency is required")
        Currency currency,

        @NotNull(message = "Amount is required")
        @DecimalMin(value = "0.01", message = "Amount must be greater than 0")
        @DecimalMax(value = "9999999999.99", message = "Amount exceeds maximum allowed")
        @Digits(integer = 10, fraction = 2, message = "Amount must have at most 10 digits and 2 decimals")
        BigDecimal amount,

        @NotNull(message = "Operation type is required")
        OperationType type
) {
}
