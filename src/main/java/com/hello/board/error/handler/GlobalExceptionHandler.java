package com.hello.board.error.handler;

import com.hello.board.response.ApiResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Objects;

import static com.hello.board.util.MessageKeys.REQUEST_VALIDATION_FAILED;

/**
 * 전역 예외 핸들러 (사용자 정의 예외는 처리 X)
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 400 예외 처리: Validation 검증 실패 시 예외 처리
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleValidationException(MethodArgumentNotValidException e) {

        // 로그에 예외 메시지 출력
        log.error("Validation 예외 발생", e);

        HttpStatus status = HttpStatus.BAD_REQUEST;

        // 해당 Validation 예외 메시지
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(DefaultMessageSourceResolvable::getDefaultMessage)
                .filter(Objects::nonNull).
                findFirst().
                orElse(REQUEST_VALIDATION_FAILED);

        return ResponseEntity.status(status).body(ApiResponse.fail(status, message));
    }
}
