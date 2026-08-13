package ga.aninf.ebank.dto;

import ga.aninf.ebank.enums.Currency;
import ga.aninf.ebank.enums.OperationType;

import java.math.BigDecimal;
import java.util.UUID;

public record OperationResponseDTO(
        UUID id,
        String reference,
        BigDecimal amount,
        Currency currency,
        UUID accountId,
        OperationType type,
        AbstractAuditResponseDTO audit
) {
}
