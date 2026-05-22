package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.INVALID_OPTION_EXCEPTION;

public class InvalidOptionException extends AbstractCustomException {

    private final String option;

    public InvalidOptionException(String option) {
        super(INVALID_OPTION_EXCEPTION);
        this.option = option;
    }

    @Override
    public String getMessageKey() {
        return INVALID_OPTION_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return new Object[]{option};
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.BAD_REQUEST;
    }
}
