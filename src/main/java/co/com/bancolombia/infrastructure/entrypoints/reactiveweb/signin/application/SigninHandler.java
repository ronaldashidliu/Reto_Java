package co.com.bancolombia.infrastructure.entrypoints.reactiveweb.signin.application;

import co.com.bancolombia.domain.shared.cqrs.ContextData;
import co.com.bancolombia.domain.usecase.signin.SigninUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SigninHandler {
    private final SigninUseCase signinUseCase;

    public Mono<ServerResponse> handle(ServerRequest request) {
        String messageId = request.headers().firstHeader("message-id");
        String xRequestId = request.headers().firstHeader("x-request-id");
        ContextData ctx = ContextData.of(messageId, xRequestId);

        return request.bodyToMono(Map.class)
                .flatMap(body -> {
                    Object e = body.get("email"); Object p = body.get("password");
                    return signinUseCase.execute(e==null? null: e.toString(), p==null? null: p.toString(), ctx);
                })
                .flatMap(sessionId -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .header("x-request-id", ctx.getXRequestId())
                        .bodyValue(Map.of("session_id", sessionId)));
    }
}
