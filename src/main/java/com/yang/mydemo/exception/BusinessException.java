package com.yang.mydemo.exception;

import com.yang.mydemo.constant.ErrorCode;
import lombok.Getter;

@Getter
public class BusinessException extends RuntimeException {

    private final String code;
    private final Object[] args; // 用于消息模板可选

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.defaultMessage());
        this.code = errorCode.code();
        this.args = null;
    }

    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.code();
        this.args = null;
    }

    public BusinessException(String code, String message) {
        super(message);
        this.code = code;
        this.args = null;
    }

    public String getCode() { return code; }
    public Object[] getArgs() { return args; }
}
