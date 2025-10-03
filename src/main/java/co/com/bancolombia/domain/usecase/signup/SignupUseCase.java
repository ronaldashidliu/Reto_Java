package co.com.bancolombia.domain.usecase.signup;

import co.com.bancolombia.domain.shared.cqrs.ContextData;
import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import co.com.bancolombia.domain.model.user.User;
import co.com.bancolombia.domain.model.user.UserEmail;
import co.com.bancolombia.domain.model.user.UserPassword;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemoryUserRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class SignupUseCase {
    private final InMemoryUserRepository repo;

    public SignupUseCase(InMemoryUserRepository repo) {
        this.repo = repo;
    }

    public Mono<Void> execute(String email, String password, ContextData ctx) {
        if (email == null || password == null) {
            return Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST));
        }
        return repo.findByEmail(email)
                .flatMap(existing -> {
                    if (existing != null) {
                        return Mono.error(new BusinessException(ConstantBusinessException.EMAIL_ALREADY_EXISTS));
                    } else {
                        return Mono.<Void>empty();
                    }
                })
                .switchIfEmpty(Mono.defer(() -> {
                    UserEmail ue = new UserEmail(email);
                    UserPassword up = new UserPassword(password);
                    User u = new User(UUID.randomUUID().toString(), ue, up);
                    return repo.save(u).then();
                }));
    }

}
