package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.MEMBER_NOT_FOUND_EXCEPTION;

public class MemberNotFoundException extends AbstractCustomException {

    private final Integer memberId;

    public MemberNotFoundException(Integer memberId) {
        super(MEMBER_NOT_FOUND_EXCEPTION);
        this.memberId = memberId;
    }

    @Override
    public String getMessageKey() {
        return MEMBER_NOT_FOUND_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return new Object[]{memberId};
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
