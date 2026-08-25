package ga.aninf.ebank.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    private final Logger log = LoggerFactory.getLogger(JWTAuthenticationFilter.class);

    @Value("${jwt.secret}")
    private String jwtSecret;

    protected void doFilterInternal(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response, @NotNull FilterChain filterChain) throws ServletException, IOException {
        try{
            String header = request.getHeader("Authorization");
            if(header == null || !header.startsWith("Bearer ")){
                filterChain.doFilter(request, response); //requete ignoré
                return;
            }
            String token = header.substring(7);
            if(token.trim().isEmpty()){
                log.warn("Token is empty");
                filterChain.doFilter(request, response);
                return;
            }
            JWTVerifier verifier =buildJWTVerifier();
            DecodedJWT decodedJWT = verifier.verify(token);
            String username = decodedJWT.getSubject();

            if( username == null || username.trim().isEmpty() ){
                filterChain.doFilter(request, response);
                return;
            }

            List<GrantedAuthority> authorities = decodedJWT.getClaims().get("roles").asList(GrantedAuthority.class);
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(username, "Bearer" + token, authorities);
            SecurityContextHolder.getContext().setAuthentication(authentication);
        } catch (JWTVerificationException e){
            log.error("JWT verification failed {}", e.getMessage());

        } catch(Exception e){
            log.error("Exception occurred {}", e.getMessage());
        }
        filterChain.doFilter(request, response);


    }
//verification du token
    private JWTVerifier buildJWTVerifier(){
     Algorithm algorithm = Algorithm.HMAC256(jwtSecret);
     return JWT.require(algorithm).build();
    }
}
