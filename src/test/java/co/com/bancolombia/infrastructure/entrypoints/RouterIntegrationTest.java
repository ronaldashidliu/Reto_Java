package co.com.bancolombia.infrastructure.entrypoints;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.AutoConfigureWebTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.springframework.http.MediaType.APPLICATION_JSON;

@SpringBootTest(
    classes = co.com.bancolombia.Application.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureWebTestClient
public class RouterIntegrationTest {
    @Autowired
    private WebTestClient client;

    @Test
    void testSignupAndSigninEndpoints() {
        client.post().uri("/signup")
                .contentType(APPLICATION_JSON)
                .bodyValue("{\"email\":\"itest@example.com\",\"password\":\"12345678\"}")
                .exchange()
                .expectStatus().isCreated();

        client.post().uri("/signup")
                .contentType(APPLICATION_JSON)
                .bodyValue("{\"email\":\"itest@example.com\",\"password\":\"12345678\"}")
                .exchange()
                .expectStatus().isEqualTo(409)
                .expectBody()
                .jsonPath("$.error.code").isEqualTo("EMAIL_ALREADY_EXISTS")
                .jsonPath("$.error.message").isEqualTo("Email ya registrado")
                .jsonPath("$.error.correlation.message_id").exists()
                .jsonPath("$.error.correlation.x_request_id").exists();

        client.post().uri("/signin")
                .contentType(APPLICATION_JSON)
                .bodyValue("{\"email\":\"itest@example.com\",\"password\":\"12345678\"}")
                .exchange()
                .expectStatus().isOk()
                .expectBody().jsonPath("$.session_id").exists();

        client.post().uri("/signin")
                .contentType(APPLICATION_JSON)
                .bodyValue("{\"email\":\"itest@example.com\",\"password\":\"wrong\"}")
                .exchange()
                .expectStatus().isUnauthorized()
                .expectBody()
                .jsonPath("$.error.code").isEqualTo("INVALID_CREDENTIALS")
                .jsonPath("$.error.message").isEqualTo("Credenciales inválidas")
                .jsonPath("$.error.correlation.message_id").exists()
                .jsonPath("$.error.correlation.x_request_id").exists();
    }
}
