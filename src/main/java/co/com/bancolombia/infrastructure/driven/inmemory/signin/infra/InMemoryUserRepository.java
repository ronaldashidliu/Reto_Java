package co.com.bancolombia.infrastructure.driven.inmemory.signin.infra;

import co.com.bancolombia.domain.model.user.User;
import reactor.core.publisher.Mono;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Component
public class InMemoryUserRepository {
    private final Map<String, User> byEmail = new ConcurrentHashMap<>();

    public Mono<User> findByEmail(String email) {
        if (email == null) return Mono.empty();
        return Mono.justOrEmpty(byEmail.get(email.toLowerCase()));
    }

    public Mono<Void> save(User user) {
        byEmail.put(user.getEmail().getValue().toLowerCase(), user);
        return Mono.empty();
    }
}
