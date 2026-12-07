package car.carenting.config;

import car.carenting.account.entity.Account;
import car.carenting.account.entity.AccountRole;
import car.carenting.account.repository.AccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class DemoDataConfig {

    private final AccountRepository accountRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    public CommandLineRunner initDemoData() {
        return args -> {
            String email = "admin@fucar.com";

            if (!accountRepository.existsByEmail(email)) {
                Account admin = Account.builder()
                        .accountName("System Administrator")
                        .email(email)
                        .password(passwordEncoder.encode("Admin@123"))
                        .role(AccountRole.ADMIN)
                        .build();

                accountRepository.save(admin);
            }
        };
    }
}