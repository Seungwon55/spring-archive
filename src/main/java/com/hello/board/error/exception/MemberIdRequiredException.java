package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.MEMBER_ID_REQUIRED_EXCEPTION;

public class MemberIdRequiredException extends AbstractCustomException {

    public MemberIdRequiredException() {
        super(MEMBER_ID_REQUIRED_EXCEPTION);
    }

    @Override
    public String getMessageKey() {
        return MEMBER_ID_REQUIRED_EXCEPTION;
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
