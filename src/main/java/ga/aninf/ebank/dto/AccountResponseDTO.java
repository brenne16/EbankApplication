package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.AccountStatus;
import ga.aninf.ebank.enums.Currency;

import java.math.BigDecimal;
import java.util.UUID;

public record AccountResponseDTO(
        UUID id,
        String number,
        String key,
        BigDecimal balance,
        Currency currency,
        AccountStatus status,
        CustomerResponseDTO customer,
        AbstractAuditResponseDTO audit) {
}
