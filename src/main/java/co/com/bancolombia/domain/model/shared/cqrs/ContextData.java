package co.com.bancolombia.domain.shared.cqrs;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ContextData {
    private final String messageId;
    private final String xRequestId;

    public static ContextData of(String messageId, String xRequestId) {
        String m = (messageId == null || messageId.isBlank()) ? java.util.UUID.randomUUID().toString() : messageId;
        String x = (xRequestId == null || xRequestId.isBlank()) ? m : xRequestId;
        return new ContextData(m, x);
    }
}
