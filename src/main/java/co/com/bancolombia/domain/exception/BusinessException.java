package co.com.bancolombia.domain.exception;

public class BusinessException extends RuntimeException {
    private final ConstantBusinessException constant;

    public BusinessException(ConstantBusinessException constant) {
        super(constant.message());
        this.constant = constant;
    }

    public ConstantBusinessException getConstant() {
        return constant;
    }
}
