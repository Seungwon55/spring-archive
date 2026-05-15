package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

/**
 * 모든 커스텀 예외의 추상 기반 클래스
 */
public abstract class AbstractCustomException extends RuntimeException {

    protected AbstractCustomException(String message) {
        super(message);
    }

    protected AbstractCustomException(String message, Throwable cause) {
        super(message, cause);
    }

    // 메시징 처리
    public abstract String getMessageKey();

    // 메시징 처리를 위한 파라미터
    public abstract Object[] getArguments();

    // 예외 상태 코드 지정g
    public abstract HttpStatus getStatus();
}
