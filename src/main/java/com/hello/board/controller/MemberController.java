package com.hello.board.controller;

import com.hello.board.dto.request.LoginRequest;
import com.hello.board.dto.response.MemberResponse;
import com.hello.board.response.ApiResponse;
import com.hello.board.service.MemberService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static com.hello.board.util.MessageKeys.LOGIN_MEMBER;
import static com.hello.board.util.MessageKeys.MEMBER_LOGIN_SUCCESS;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;
    private final MessageSourceAccessor messageSourceAccessor;

    /* 로그인 */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<MemberResponse>> login(
            @ModelAttribute LoginRequest loginRequest,
            HttpSession session
    ) {
        MemberResponse memberResponse = memberService.login(loginRequest);
        session.setAttribute(LOGIN_MEMBER, memberResponse); // 세션을 통한 로그인 설정

        String message = messageSourceAccessor.getMessage(MEMBER_LOGIN_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, memberResponse));
    }
}
