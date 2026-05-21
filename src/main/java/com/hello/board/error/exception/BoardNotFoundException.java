package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.BOARD_NOT_FOUND_EXCEPTION;

public class BoardNotFoundException extends AbstractCustomException {

    private final Integer bno;

    public BoardNotFoundException(Integer bno) {
        super(BOARD_NOT_FOUND_EXCEPTION);
        this.bno = bno;
    }

    @Override
    public String getMessageKey() {
        return BOARD_NOT_FOUND_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return new Object[]{bno};
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.NOT_FOUND;
    }
}
