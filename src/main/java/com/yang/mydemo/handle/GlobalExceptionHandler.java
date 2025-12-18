package com.yang.mydemo.handle;

import com.yang.mydemo.constant.CommonErrorCode;
import com.yang.mydemo.exception.BusinessException;
import com.yang.mydemo.utils.Result;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private String traceId() {
        String tid = MDC.get("traceId");
        return tid != null ? tid : "N/A";
    }

    /** 1) 业务异常：可预期，通常不打 ERROR */
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Result<Void>> handleBiz(BusinessException ex) {
        log.warn("BizException, code={}, msg={}, traceId={}", ex.getCode(), ex.getMessage(), traceId());
        return ResponseEntity
                .ok(Result.fail(ex.getCode(), ex.getMessage(), traceId())); // 也可返回 400，看你们规范
    }

    /** 2) 参数校验异常（Spring Validation） */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Result<Void>> handleValid(MethodArgumentNotValidException ex) {
        String msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(e -> e.getField() + " " + e.getDefaultMessage())
                .orElse(CommonErrorCode.PARAM_INVALID.defaultMessage());

        log.warn("Validation failed: {}, traceId={}", msg, traceId());
        return ResponseEntity.badRequest()
                .body(Result.fail(CommonErrorCode.PARAM_INVALID.code(), msg, traceId()));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Result<Void>> handleConstraint(ConstraintViolationException ex) {
        log.warn("ConstraintViolation: {}, traceId={}", ex.getMessage(), traceId());
        return ResponseEntity.badRequest()
                .body(Result.fail(CommonErrorCode.PARAM_INVALID.code(), "参数校验失败", traceId()));
    }

    /** 3) 认证/鉴权类 */
    @ExceptionHandler({AccessDeniedException.class})
    public ResponseEntity<Result<Void>> handleForbidden(Exception ex) {
        log.warn("Forbidden, traceId={}", traceId());
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(Result.fail(CommonErrorCode.FORBIDDEN.code(), CommonErrorCode.FORBIDDEN.defaultMessage(), traceId()));
    }

    /** 4) 兜底异常：不可预期，打 ERROR，并隐藏细节 */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Result<Void>> handleUnknown(Exception ex) {
        log.error("Unhandled exception, traceId={}", traceId(), ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Result.fail(CommonErrorCode.INTERNAL_ERROR.code(),
                        CommonErrorCode.INTERNAL_ERROR.defaultMessage(),
                        traceId()));
    }
}

