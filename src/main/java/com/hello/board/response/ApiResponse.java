package com.hello.board.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Getter;
import org.springframework.http.HttpStatus;

/**
 * API 응답의 표준 형태를 정의하는 클래스입니다.
 */
@Getter
@JsonPropertyOrder({"success", "code", "message", "data"})
public class ApiResponse<T> {

    private final boolean success;
    private final int code;
    private final String message;
    private final T data;

    private ApiResponse(boolean success, HttpStatus status, String message, T data) {
        this.success = success;
        this.code = status.value();
        this.message = message;
        this.data = data;
    }

    // 성공 응답 (데이터 X)
    public static <T> ApiResponse<T> success(HttpStatus status, String message) {
        return new ApiResponse<>(true, status, message, null);
    }

    // 성공 응답 (데이터 O)
    public static <T> ApiResponse<T> success(HttpStatus status, String message, T data) {
        return new ApiResponse<>(true, status, message, data);
    }

    // 실패 응답 (데이터 X)
    public static <T> ApiResponse<T> fail(HttpStatus status, String message) {
        return new ApiResponse<>(false, status, message, null);
    }

    // 실패 응답 (데이터 O)
    public static <T> ApiResponse<T> fail(HttpStatus status, String message, T data) {
        return new ApiResponse<>(false, status, message, data);
    }
}
