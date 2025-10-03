package co.com.bancolombia.domain.exception;

import org.springframework.http.HttpStatus;

public enum ConstantBusinessException {
    EMAIL_ALREADY_EXISTS("EMAIL_ALREADY_EXISTS", "Email ya registrado", HttpStatus.CONFLICT),
    INVALID_EMAIL_FORMAT("INVALID_EMAIL_FORMAT", "Formato inválido de email", HttpStatus.BAD_REQUEST),
    WEAK_PASSWORD("WEAK_PASSWORD", "La contraseña es demasiado débil", HttpStatus.BAD_REQUEST),
    MALFORMED_REQUEST("MALFORMED_REQUEST", "El request está mal formado", HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND("USER_NOT_FOUND", "Usuario no encontrado", HttpStatus.NOT_FOUND),
    INVALID_CREDENTIALS("INVALID_CREDENTIALS", "Credenciales inválidas", HttpStatus.UNAUTHORIZED);

    private final String code;
    private final String message;
    private final HttpStatus httpStatus;

    ConstantBusinessException(String code, String message, HttpStatus httpStatus) {
        this.code = code;
        this.message = message;
        this.httpStatus = httpStatus;
    }

    public String code() { return code; }
    public String message() { return message; }
    public HttpStatus httpStatus() { return httpStatus; }
}
