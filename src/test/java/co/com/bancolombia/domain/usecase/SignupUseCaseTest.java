package co.com.bancolombia.domain.usecase;

import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import co.com.bancolombia.domain.usecase.signup.SignupUseCase;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemorySessionRepository;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemoryUserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import reactor.test.StepVerifier;

public class SignupUseCaseTest {

    private SignupUseCase useCase;

    @BeforeEach
    void setup() {
        InMemoryUserRepository repo = new InMemoryUserRepository();
        useCase = new SignupUseCase(repo);
    }

    @Test
    void testSignupHappyAndDuplicateAndWeakEmail() {
        StepVerifier.create(useCase.execute("test@example.com","12345678", null))
                .verifyComplete();

        StepVerifier.create(useCase.execute("test@example.com","12345678", null))
                .expectErrorMatches(throwable -> throwable instanceof BusinessException &&
                        ((BusinessException) throwable).getConstant() == ConstantBusinessException.EMAIL_ALREADY_EXISTS)
                .verify();

        StepVerifier.create(useCase.execute("bad","12345678", null))
                .expectError(BusinessException.class)
                .verify();

        StepVerifier.create(useCase.execute("ok2@example.com","123", null))
                .expectError(BusinessException.class)
                .verify();
    }
}
