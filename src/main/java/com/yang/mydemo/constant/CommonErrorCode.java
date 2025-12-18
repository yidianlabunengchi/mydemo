package com.yang.mydemo.constant;


public enum CommonErrorCode implements ErrorCode {
    PARAM_INVALID("A0400", "参数校验失败"),
    BIZ_ERROR("B0001", "业务处理失败"),
    UNAUTHORIZED("A0401", "未授权"),
    FORBIDDEN("A0403", "无权限"),
    INTERNAL_ERROR("B0500", "系统繁忙，请稍后再试");

    private final String code;
    private final String msg;
    CommonErrorCode(String code, String msg) { this.code = code; this.msg = msg; }
    public String code() { return code; }
    public String defaultMessage() { return msg; }
}
