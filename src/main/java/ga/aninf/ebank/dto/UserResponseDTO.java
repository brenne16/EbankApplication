package ga.aninf.ebank.dto;
import ga.aninf.ebank.entity.Role;

import java.util.*;

public record UserResponseDTO(
  UUID id, String firstname,
  String lastname, String email,
  Boolean enabled,
  AbstractAuditResponseDTO ToAudit,
  List<Role> roles) {}
