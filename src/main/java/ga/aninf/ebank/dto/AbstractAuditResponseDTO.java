package ga.aninf.ebank.dto;

import java.time.Instant;

public record AbstractAuditResponseDTO(String createdBy, Instant createdDate, String lastModifiedBy, Instant lastModifiedDate) {
}
