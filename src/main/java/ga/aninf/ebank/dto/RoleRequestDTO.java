package ga.aninf.ebank.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RoleRequestDTO(
  @NotBlank @Size(min = 1, max = 100)
  String name,
  @Size(max = 250) String description) {}
