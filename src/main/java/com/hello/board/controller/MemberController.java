package com.hello.board.controller;

import com.hello.board.dto.request.LoginRequest;
import com.hello.board.dto.request.MemberRequest;
import com.hello.board.dto.response.MemberResponse;
import com.hello.board.response.ApiResponse;
import com.hello.board.service.MemberService;
import com.hello.board.util.SessionManager;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.hello.board.util.MessageKeys.*;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final SessionManager sessionManager;
    private final MessageSourceAccessor messageSourceAccessor;

    /* 로그인 */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<MemberResponse>> login(
            @Valid @ModelAttribute LoginRequest loginRequest,
            HttpSession session
    ) {
        MemberResponse memberResponse = memberService.login(loginRequest);
        sessionManager.login(session, memberResponse.getMemberId()); // 세션을 통한 로그인 설정

        String message = messageSourceAccessor.getMessage(MEMBER_LOGIN_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, memberResponse));
    }

    /* 로그아웃 */
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse<Void>> logout(
            HttpSession session
    ) {
        sessionManager.logout(session);

        String message = messageSourceAccessor.getMessage(MEMBER_LOGOUT_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message));
    }

    /* 회원 가입*/
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse<Void>> signup(
            @Valid @ModelAttribute MemberRequest memberRequest
    ) {
        memberService.signup(memberRequest);

        String message = messageSourceAccessor.getMessage(MEMBER_SIGNUP_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.CREATED, message));
    }
}
