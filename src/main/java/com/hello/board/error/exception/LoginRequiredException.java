package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.MEMBER_LOGIN_REQUIRED_EXCEPTION;

public class LoginRequiredException extends AbstractCustomException {

    public LoginRequiredException() {
        super(MEMBER_LOGIN_REQUIRED_EXCEPTION);
    }

    @Override
    public String getMessageKey() {
        return MEMBER_LOGIN_REQUIRED_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return null;
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
