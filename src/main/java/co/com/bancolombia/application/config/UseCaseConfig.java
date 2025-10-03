package co.com.bancolombia.application.config;

import co.com.bancolombia.domain.usecase.signup.SignupUseCase;
import co.com.bancolombia.domain.usecase.signin.SigninUseCase;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemorySessionRepository;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemoryUserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfig {

    @Bean
    public SignupUseCase signupUseCase(InMemoryUserRepository userRepository) {
        return new SignupUseCase(userRepository);
    }

    @Bean
    public SigninUseCase signinUseCase(InMemoryUserRepository userRepository,
                                       InMemorySessionRepository sessionRepository) {
        return new SigninUseCase(userRepository, sessionRepository);
    }
}
