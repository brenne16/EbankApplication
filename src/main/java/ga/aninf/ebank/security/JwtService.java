package ga.aninf.ebank.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class JwtService {

    private final Logger log = LoggerFactory.getLogger(this.getClass());

    @Value("${jwt.secret}")
    private String jwtSecret;

    @Value("${jwt.expiration}")
    private Long jwtExpiration;


    public String generateJwtToken(User user) {

        Date now = new Date();
        Date expiration = new Date(now.getTime() + jwtExpiration);
        List<String> roles = user.getRoles().stream().map(Role::getName).toList();
        try {
            Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
            return JWT.create()
                    .withIssuer("auth0")
                    .withSubject(user.getEmail())
                    .withExpiresAt(expiration)
                    .withClaim("Nom",user.getFirstname())
                    .withClaim("roles",roles)
                    .sign(algorithm);
        } catch (JWTCreationException exception){
            // Invalid Signing configuration / Couldn't convert Claims.
            log.error(exception.getMessage());
            return null;
        }
    }
}
