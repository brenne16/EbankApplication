package ga.aninf.ebank;

import ga.aninf.ebank.entity.Role;
import ga.aninf.ebank.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@EnableJpaAuditing(auditorAwareRef = "auditor")
@SpringBootApplication
public class EbankApplication {

    static void main(String[] args) {
        SpringApplication.run(EbankApplication.class, args);
    }



    @Bean
    CommandLineRunner init(RoleRepository repo) {
        return _ -> {
            if (repo.count() == 0) {
                Role roleAdmin = Role.builder()
                        .name("ADMIN")
                        .description("Administrator")
                        .build();

                Role roleUser = Role.builder()
                        .name("USER")
                        .description("User")
                        .build();

                repo.save(roleAdmin);
                repo.save(roleUser);
            }

        };
    }

}
