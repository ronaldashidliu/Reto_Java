package co.com.bancolombia.infrastructure.entrypoints;

import co.com.bancolombia.infrastructure.entrypoints.reactiveweb.signin.application.SigninHandler;
import co.com.bancolombia.infrastructure.entrypoints.reactiveweb.signup.application.SignupHandler;
import co.com.bancolombia.domain.exception.BusinessException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;

import java.util.Collections;
import java.util.Map;
import java.util.UUID;

import static org.springframework.web.reactive.function.server.RequestPredicates.POST;

@Configuration
public class RouterRest {

        @Bean
        public RouterFunction<ServerResponse> routes(SignupHandler signupHandler, SigninHandler signinHandler) {
                RouterFunction<ServerResponse> router = RouterFunctions.route(POST("/signup"), signupHandler::handle)
                                .andRoute(POST("/signin"), signinHandler::handle);

                return router.filter((request, next) -> next.handle(request)
                                .onErrorResume(BusinessException.class,
                                                ex -> ServerResponse.status(ex.getConstant().httpStatus())
                                                                .bodyValue(buildErrorResponse(
                                                                                ex.getConstant().code(),
                                                                                ex.getConstant().message(),
                                                                                request)))

                                .onErrorResume(Exception.class,
                                                ex -> ServerResponse.status(HttpStatus.INTERNAL_SERVER_ERROR)
                                                                .bodyValue(buildErrorResponse(
                                                                                "UNEXPECTED_ERROR",
                                                                                "Ha ocurrido un error inesperado",
                                                                                request))));
        }

        private Map<String, Object> buildErrorResponse(String code, String message, ServerRequest request) {
                String messageId = request.headers().firstHeader("message-id");
                String requestId = request.headers().firstHeader("x-request-id");

                if (messageId == null || messageId.isBlank()) {
                        messageId = UUID.randomUUID().toString();
                }
                if (requestId == null || requestId.isBlank()) {
                        requestId = UUID.randomUUID().toString();
                }

                return Map.of(
                                "error", Map.of(
                                                "code", code,
                                                "message", message,
                                                "details", Collections.emptyMap(),
                                                "correlation", Map.of(
                                                                "message_id", messageId,
                                                                "x_request_id", requestId)));
        }

}
