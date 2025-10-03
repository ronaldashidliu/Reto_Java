package co.com.bancolombia.domain.usecase.signin;

import co.com.bancolombia.domain.shared.cqrs.ContextData;
import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemorySessionRepository;
import co.com.bancolombia.infrastructure.driven.inmemory.signin.infra.InMemoryUserRepository;
import reactor.core.publisher.Mono;

import java.util.UUID;

public class SigninUseCase {
    private final InMemoryUserRepository userRepo;
    private final InMemorySessionRepository sessionRepo;

    public SigninUseCase(InMemoryUserRepository userRepo, InMemorySessionRepository sessionRepo) {
        this.userRepo = userRepo;
        this.sessionRepo = sessionRepo;
    }

    public Mono<String> execute(String email, String password, ContextData ctx) {
        if (email == null || password == null) {
            return Mono.error(new BusinessException(ConstantBusinessException.MALFORMED_REQUEST));
        }
        return userRepo.findByEmail(email)
                .switchIfEmpty(Mono.error(new BusinessException(ConstantBusinessException.USER_NOT_FOUND)))
                .flatMap(user -> {
                    if (!user.getPassword().getValue().equals(password)) {
                        return Mono.error(new BusinessException(ConstantBusinessException.INVALID_CREDENTIALS));
                    }
                    String sessionId = UUID.randomUUID().toString();
                    return sessionRepo.save(sessionId, user.getEmail().getValue()).then(Mono.just(sessionId));
                });
    }
}
