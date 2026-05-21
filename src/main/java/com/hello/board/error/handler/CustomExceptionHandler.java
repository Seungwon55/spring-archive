package com.hello.board.error.handler;

import com.hello.board.error.exception.AbstractCustomException;
import com.hello.board.response.ApiResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import static com.hello.board.util.MessageKeys.CUSTOM_EXCEPTION;

/**
 * 사용자 정의 예외를 다루는 클래스 (GlobalExceptionHandler 보다 먼저 예외 처리)
 */
@RestControllerAdvice("com.hello.board.controller")
@Order(Ordered.HIGHEST_PRECEDENCE)
@RequiredArgsConstructor
@Slf4j
public class CustomExceptionHandler {

    private final MessageSourceAccessor messageSourceAccessor;

    // 사용자 정의 예외 처리
    @ExceptionHandler(AbstractCustomException.class)
    public ResponseEntity<ApiResponse<Void>> handleCustomException(AbstractCustomException e) {
        log.error("예외 : {}", e.getMessage(), e);

        String message = messageSourceAccessor.getMessage(e.getMessageKey(), e.getArguments(), CUSTOM_EXCEPTION);

        return ResponseEntity.status(e.getStatus()).body(ApiResponse.fail(e.getStatus(), message));
    }
}
