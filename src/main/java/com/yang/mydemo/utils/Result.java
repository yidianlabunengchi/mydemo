package com.yang.mydemo.utils;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private boolean success;
    private String code;
    private String message;
    private T data;
    private String traceId;

    public static <T> Result<T> ok(T data, String traceId) {
        Result<T> r = new Result<>();
        r.success = true;
        r.code = "200";
        r.message = "OK";
        r.data = data;
        r.traceId = traceId;
        return r;
    }

    public static <T> Result<T> fail(String code, String message, String traceId) {
        Result<T> r = new Result<>();
        r.success = false;
        r.code = code;
        r.message = message;
        r.traceId = traceId;
        return r;
    }
}

