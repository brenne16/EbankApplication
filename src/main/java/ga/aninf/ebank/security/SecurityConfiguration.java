package ga.aninf.ebank.security;

import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.*;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

import static org.springframework.security.config.http.SessionCreationPolicy.STATELESS;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true) //les preAuthorize ne fonctionne pas sans ça
@Slf4j
@RequiredArgsConstructor
public class SecurityConfiguration {

    private static final long MAX_AGE_SECS = 31536000L;
    private final JWTAuthenticationFilter jwtAuthenticationFilter;
    private final AuthenticationProvider authenticationProvider;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)  {
        http.csrf(AbstractHttpConfigurer::disable)
                .headers(this::headersConfigurer)
                .authorizeHttpRequests(//this::configureAuthorizations
                        auth -> auth
                                .requestMatchers("/api/auth/**").permitAll()
                                .requestMatchers("/api/roles/**").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/users/**").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/roles/**").permitAll()
                                .requestMatchers(HttpMethod.GET,"/api/roles/lister/**").permitAll()
                                .requestMatchers(HttpMethod.PATCH,"/api/users/add-role/{userId}/roles/{roleId}").authenticated()
                                .requestMatchers(HttpMethod.PATCH,"/api/users/remove-role/{userId}/roles/{roleId}").authenticated()
                                .requestMatchers(HttpMethod.PUT, "/api/users/{id}").authenticated()
                                .requestMatchers(HttpMethod.DELETE, "/api/users/{id}").authenticated()
                                .requestMatchers(HttpMethod.GET,"/api/roles/by-name/{name}").permitAll()
                                .requestMatchers(HttpMethod.PUT,"/api/roles/{id}").authenticated()
                                .requestMatchers(HttpMethod.DELETE,"/api/roles/{id}").authenticated()


                )
                .sessionManagement(this::configureSessionManagement)
                .authenticationProvider(authenticationProvider)
                .addFilterBefore(jwtAuthenticationFilter, BasicAuthenticationFilter.class);
        return http.build();



    }

    private void headersConfigurer(HeadersConfigurer<HttpSecurity> headers){
        if(headers == null){
            return;
        }
        headers.frameOptions(HeadersConfigurer.FrameOptionsConfig:: deny)
                .contentTypeOptions(Customizer.withDefaults())
                .httpStrictTransportSecurity(hstsConfig -> hstsConfig
                        .maxAgeInSeconds(MAX_AGE_SECS)
                        .includeSubDomains(true));

    }

    private void configureAuthorizations(AuthorizeHttpRequestsConfigurer<HttpSecurity>.@NotNull AuthorizationManagerRequestMatcherRegistry requests){
        requests  .requestMatchers(getPublicEndpoints()).permitAll()
                .anyRequest().authenticated();
    }

    private void configureSessionManagement(SessionManagementConfigurer<HttpSecurity> session){
        session.sessionCreationPolicy(STATELESS);
    }

    private String[] getPublicEndpoints (){
        return new String[] {"/api/v1/login"};
    }


    private void corsConfigurer(CorsConfigurer<?> configurer){

    }
}
