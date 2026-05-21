package com.hello.board.error.exception;

import org.springframework.http.HttpStatus;

import static com.hello.board.util.MessageKeys.BOARD_ACCESS_DENIED_EXCEPTION;

public class BoardAccessDeniedException extends AbstractCustomException {

    private final Integer boardMemberId;
    private final Integer loginMemberId;

    public BoardAccessDeniedException(Integer boardMemberId, Integer loginMemberId) {
        super(BOARD_ACCESS_DENIED_EXCEPTION);
        this.boardMemberId = boardMemberId;
        this.loginMemberId = loginMemberId;
    }

    @Override
    public String getMessageKey() {
        return BOARD_ACCESS_DENIED_EXCEPTION;
    }

    @Override
    public Object[] getArguments() {
        return new Object[]{boardMemberId, loginMemberId};
    }

    @Override
    public HttpStatus getStatus() {
        return HttpStatus.FORBIDDEN;
    }
}
