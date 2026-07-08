package com.fins.cloud.common.exception;

import com.fins.cloud.common.api.ResultCode;
import lombok.Getter;

/**
 * 业务异常。在业务层抛出,由全局异常处理器统一转 {@link com.fins.cloud.common.api.Result}。
 */
@Getter
public class BusinessException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    private final int code;

    public BusinessException(String message) {
        super(message);
        this.code = ResultCode.FAILED.getCode();
    }

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ResultCode resultCode) {
        super(resultCode.getMessage());
        this.code = resultCode.getCode();
    }
}
