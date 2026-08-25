package ga.aninf.ebank.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.jspecify.annotations.Nullable;

public record UserRequestDTO(
  @Size(max = 100)
  String firstname,
  @NotBlank @Size(max = 100) String lastname,

  @NotBlank(message="l'email ne doit pas etre null ou vide")
  @Email(message="l'email doit etre bien formé")
  @Size(max = 255)
  String email,

  @Nullable  @Size(max = 100) String password ) {
  public String getEmail() {
    return email;
  }

  public  String getPassword() {
    return password;
  }
}


