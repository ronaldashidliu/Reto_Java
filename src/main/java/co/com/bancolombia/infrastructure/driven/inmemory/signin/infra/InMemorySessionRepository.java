package co.com.bancolombia.infrastructure.driven.inmemory.signin.infra;

import reactor.core.publisher.Mono;
import org.springframework.stereotype.Component;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

@Component
public class InMemorySessionRepository {
    private final Map<String, String> sessionToEmail = new ConcurrentHashMap<>();

    public Mono<Void> save(String sessionId, String email) {
        sessionToEmail.put(sessionId, email.toLowerCase());
        return Mono.empty();
    }

    public Mono<String> findEmailBySession(String sessionId) {
        return Mono.justOrEmpty(sessionToEmail.get(sessionId));
    }
}
