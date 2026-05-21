package com.hello.board.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/**
 * 공통 메시지 키 상수를 관리하는 유틸 클래스
 */
@NoArgsConstructor(access = AccessLevel.PRIVATE) // 유틸 클래스 생성자 접근 제한
public final class MessageKeys {

    // Validation 메시징
    public static final String REQUEST_VALIDATION_FAILED = "{request.validation.failed}";

    // 예외
    public static final String CUSTOM_EXCEPTION = "custom.exception";
    public static final String MEMBER_NOT_FOUND_EXCEPTION = "member.not.found.exception";
    public static final String MEMBER_LOGIN_FAILED_EXCEPTION = "member.login.failed.exception";
    public static final String MEMBER_ID_REQUIRED_EXCEPTION = "member.id.required.exception";

    // 게시판
    public static final String BOARD_LIST_SUCCESS = "board.list.success";
    public static final String BOARD_DETAIL_SUCCESS = "board.detail.success";
    public static final String BOARD_CREATE_SUCCESS = "board.create.success";

    // 회원
    public static final String MEMBER_LOGIN_SUCCESS = "member.login.success";
    public static final String MEMBER_LOGOUT_SUCCESS = "member.logout.success";
    public static final String MEMBER_SIGNUP_SUCCESS = "member.signup.success";

    // 세션
    public static final String SESSION_LOGIN_MEMBERID = "loginMember";
}
