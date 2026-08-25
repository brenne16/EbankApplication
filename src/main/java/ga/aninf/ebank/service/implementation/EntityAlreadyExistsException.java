package ga.aninf.ebank.service.implementation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class EntityAlreadyExistsException extends Throwable {
    public EntityAlreadyExistsException(@NotBlank @Size(min = 1, max = 100) String s) {
    }
}
