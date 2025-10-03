package co.com.bancolombia.domain.usecase;

import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import co.com.bancolombia.domain.usecase.signin.SigninUseCase;  
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemorySessionRepository;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemoryUserRepository;
import co.com.bancolombia.domain.usecase.signup.SignupUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

public class SigninUseCaseTest {

    private SigninUseCase signinUseCase;
    private SignupUseCase signupUseCase;

    @BeforeEach
    void setup() {
        InMemoryUserRepository userRepo = new InMemoryUserRepository();
        InMemorySessionRepository sessionRepo = new InMemorySessionRepository();
        signupUseCase = new SignupUseCase(userRepo);
        signinUseCase = new SigninUseCase(userRepo, sessionRepo);
    }

    @Test
    void testSigninScenarios() {
        StepVerifier.create(signupUseCase.execute("login@example.com","supersecret", null))
                .verifyComplete();

        StepVerifier.create(signinUseCase.execute("login@example.com","supersecret", null))
                .expectNextCount(1)
                .verifyComplete();

        StepVerifier.create(signinUseCase.execute("noone@example.com","x", null))
                .expectErrorMatches(throwable -> throwable instanceof BusinessException &&
                        ((BusinessException) throwable).getConstant() == ConstantBusinessException.USER_NOT_FOUND)
                .verify();

        StepVerifier.create(signinUseCase.execute("login@example.com","wrong", null))
                .expectErrorMatches(throwable -> throwable instanceof BusinessException &&
                        ((BusinessException) throwable).getConstant() == ConstantBusinessException.INVALID_CREDENTIALS)
                .verify();
    }
}
