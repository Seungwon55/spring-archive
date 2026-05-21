package com.hello.board.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter @ToString
@AllArgsConstructor
public class LoginRequest {

    private String loginId;
    private String password;
    private boolean rememberId;
}
