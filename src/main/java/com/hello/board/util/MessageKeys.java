package com.hello.board.util;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

/* 공통 메시지 키 상수를 관리하는 유틸 클래스 */
@NoArgsConstructor(access = AccessLevel.PRIVATE) // 유틸 클래스 생성자 접근 제한
public final class MessageKeys {

    // Validation 메시징
    public static final String REQUEST_VALIDATION_FAILED = "{request.validation.failed}";
    public static final String BOARD_TITLE_REQUIRED = "{board.title.required}";
    public static final String BOARD_TITLE_SIZE = "{board.title.size}";
    public static final String BOARD_CONTENT_REQUIRED = "{board.content.required}";
    public static final String BOARD_CONTENT_SIZE = "{board.content.size}";
    public static final String MEMBER_LOGINID_REQUIRED = "{member.loginId.required}";
    public static final String MEMBER_LOGINID_SIZE = "{member.loginId.size}";
    public static final String MEMBER_LOGINID_PATTERN = "{member.loginId.pattern}";
    public static final String MEMBER_PASSWORD_REQUIRED = "{member.password.required}";
    public static final String MEMBER_PASSWORD_SIZE = "{member.password.size}";
    public static final String MEMBER_PASSWORD_PATTERN = "{member.password.pattern}";
    public static final String MEMBER_NAME_REQUIRED = "{member.name.required}";
    public static final String MEMBER_NAME_SIZE = "{member.name.size}";
    public static final String MEMBER_TEL_REQUIRED = "{member.tel.required}";
    public static final String MEMBER_TEL_PATTERN = "{member.tel.pattern}";
    public static final String MEMBER_EMAIL_REQUIRED = "{member.email.required}";
    public static final String MEMBER_EMAIL_PATTERN = "{member.email.pattern}";


    // 예외
    public static final String CUSTOM_EXCEPTION = "custom.exception";
    public static final String MEMBER_NOT_FOUND_EXCEPTION = "member.not.found.exception";
    public static final String MEMBER_LOGIN_FAILED_EXCEPTION = "member.login.failed.exception";
    public static final String MEMBER_LOGIN_REQUIRED_EXCEPTION = "member.login.required.exception";
    public static final String BOARD_NOT_FOUND_EXCEPTION = "board.not.found.exception";
    public static final String BOARD_ACCESS_DENIED_EXCEPTION = "board.access.denied.exception";
    public static final String INVALID_OPTION_EXCEPTION = "searchCondition.invalid.option.exception";

    // 게시판
    public static final String BOARD_LIST_SUCCESS = "board.list.success";
    public static final String BOARD_DETAIL_SUCCESS = "board.detail.success";
    public static final String BOARD_CREATE_SUCCESS = "board.create.success";
    public static final String BOARD_DELETE_SUCCESS = "board.delete.success";
    public static final String BOARD_UPDATE_SUCCESS = "board.update.success";

    // 회원
    public static final String MEMBER_LOGIN_SUCCESS = "member.login.success";
    public static final String MEMBER_LOGOUT_SUCCESS = "member.logout.success";
    public static final String MEMBER_SIGNUP_SUCCESS = "member.signup.success";
}
