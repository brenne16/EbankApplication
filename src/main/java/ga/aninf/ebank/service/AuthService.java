package ga.aninf.ebank.service;


import ga.aninf.ebank.dto.LoginRequestDTO;
import ga.aninf.ebank.dto.LoginResponseDTO;
import ga.aninf.ebank.dto.RegisterRequestDTO;
import ga.aninf.ebank.entity.User;

public interface AuthService {
    LoginResponseDTO login(LoginRequestDTO loginRequestDTO);
    User register(RegisterRequestDTO registerRequestDTO);
}
