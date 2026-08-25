package ga.aninf.ebank.service.implementation;

import ga.aninf.ebank.dto.LoginRequestDTO;
import ga.aninf.ebank.dto.LoginResponseDTO;
import ga.aninf.ebank.dto.RegisterRequestDTO;
import ga.aninf.ebank.entity.User;
import ga.aninf.ebank.repository.UserRepository;
import ga.aninf.ebank.security.JwtService;
import ga.aninf.ebank.service.AuthService;
import ga.aninf.ebank.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

  private final UserRepository userRepository;
  private final JwtService jwtService;
  private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @Override
    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        log.info("Login request: {}", loginRequestDTO);
        Authentication authenticationRequest = new UsernamePasswordAuthenticationToken(
                loginRequestDTO.email(), loginRequestDTO.password()
        );
         Authentication authenticationResponse = authenticationManager.authenticate(authenticationRequest);
         if(authenticationResponse.isAuthenticated()) {
             User user= userRepository.findByEmail(loginRequestDTO.email()).orElseThrow(
                     () -> new RuntimeException("User not found")
             );
             String token= jwtService.generateJwtToken(user);
             return new LoginResponseDTO(token);
         }
        throw new BadCredentialsException("Authentification échoué!!");
    }

    public User register(RegisterRequestDTO registerRequestDTO){
        User user=new User();
        user.setEmail(registerRequestDTO.email());
        user.setPassword(passwordEncoder.encode(registerRequestDTO.password()));
        user.setFirstname(registerRequestDTO.Nom());
        user.setLastname(registerRequestDTO.Prenom());

        return userRepository.save(user);

    }
}
