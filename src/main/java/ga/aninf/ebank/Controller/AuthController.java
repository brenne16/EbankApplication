package ga.aninf.ebank.Controller;


import ga.aninf.ebank.dto.LoginRequestDTO;
import ga.aninf.ebank.dto.LoginResponseDTO;
import ga.aninf.ebank.dto.RegisterRequestDTO;
import ga.aninf.ebank.dto.RegisterResponseDTO;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")

public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody @Valid LoginRequestDTO loginRequestDTO){
        return authService.login(loginRequestDTO);

    }

    @PostMapping("/register")
    public User register(@RequestBody @Valid RegisterRequestDTO registerRequestDTO){
        return authService.register(registerRequestDTO);

    }
}
