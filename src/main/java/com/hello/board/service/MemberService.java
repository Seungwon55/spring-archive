package com.hello.board.service;

import com.hello.board.dto.request.LoginRequest;
import com.hello.board.dto.request.MemberRequest;
import com.hello.board.dto.response.MemberResponse;

public interface MemberService {

    /* 로그인 */
    MemberResponse login(LoginRequest loginRequest);

    /* 회원 생성 */
    void signup(MemberRequest memberRequest);
}
