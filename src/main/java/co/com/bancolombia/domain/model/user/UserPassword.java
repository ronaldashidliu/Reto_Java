package co.com.bancolombia.domain.model.user;

import co.com.bancolombia.domain.exception.BusinessException;
import co.com.bancolombia.domain.exception.ConstantBusinessException;
import lombok.Getter;

@Getter
public class UserPassword {
    private final String value;

    public UserPassword(String value) {
        if (value == null || value.length() < 8) {
            throw new BusinessException(ConstantBusinessException.WEAK_PASSWORD);
        }
        this.value = value;
    }
}
