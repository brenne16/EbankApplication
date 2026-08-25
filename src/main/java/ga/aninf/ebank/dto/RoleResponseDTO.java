package ga.aninf.ebank.dto;
import java.util.*;

public record RoleResponseDTO(
  UUID id, String name,
  String description,
  AbstractAuditResponseDTO audit) {}
