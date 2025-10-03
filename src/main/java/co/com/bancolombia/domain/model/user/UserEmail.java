package co.com.bancolombia.domain.model.user;

import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import lombok.Getter;

@Getter
public class UserEmail {
    private final String value;

    public UserEmail(String value) {
        if (value == null || !value.matches("^\\S+@\\S+\\.\\S+$")) {
            throw new BusinessException(ConstantBusinessException.INVALID_EMAIL_FORMAT);
        }
        this.value = value.toLowerCase();
    }
}
