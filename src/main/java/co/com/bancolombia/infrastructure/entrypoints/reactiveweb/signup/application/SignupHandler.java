package co.com.bancolombia.infrastructure.entrypoints.reactiveweb.signup.application;

import co.com.bancolombia.domain.shared.cqrs.ContextData;
import co.com.bancolombia.domain.usecase.signup.SignupUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import java.util.Map;

@Component
@RequiredArgsConstructor
public class SignupHandler {

    private final SignupUseCase signupUseCase;

    public Mono<ServerResponse> handle(ServerRequest request) {
        String messageId = request.headers().firstHeader("message-id");
        String xRequestId = request.headers().firstHeader("x-request-id");
        ContextData ctx = ContextData.of(messageId, xRequestId);

        return request.bodyToMono(Map.class)
                .flatMap(body -> {
                    Object e = body.get("email"); Object p = body.get("password");
                    return signupUseCase.execute(e == null? null: e.toString(), p==null? null: p.toString(), ctx);
                })
                .then(ServerResponse.status(HttpStatus.CREATED)
                        .header("x-request-id", ctx.getXRequestId())
                        .build());
    }
}
