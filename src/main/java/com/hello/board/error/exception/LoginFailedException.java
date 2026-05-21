package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.MEMBER_LOGIN_FAILED_EXCEPTION;

public class LoginFailedException extends AbstractCustomException {

    public LoginFailedException() {
        super(MEMBER_LOGIN_FAILED_EXCEPTION);
    }

    @Override
    public String getMessageKey() {
        return MEMBER_LOGIN_FAILED_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return null;
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.UNAUTHORIZED;
    }
}
