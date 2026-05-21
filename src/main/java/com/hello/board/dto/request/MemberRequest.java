package com.hello.board.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter @ToString
@AllArgsConstructor
public class MemberRequest {

    private String loginId;
    private String password;
    private String name;
    private String tel;
    private String email;
}
