package com.hello.board.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import static com.hello.board.util.MessageKeys.*;

@Getter @ToString
@AllArgsConstructor
public class MemberRequest {

    @NotBlank(message = MEMBER_LOGINID_REQUIRED)
    @Size(min = 4, max = 20, message = MEMBER_LOGINID_SIZE)
    @Pattern(regexp = "^[a-zA-Z0-9]+$", message = MEMBER_LOGINID_PATTERN)
    private String loginId;

    @NotBlank(message = MEMBER_PASSWORD_REQUIRED)
    @Size(min = 8, max = 20, message = MEMBER_PASSWORD_SIZE)
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\\\d)(?=.*[@$!%*#?&]).*$", message = MEMBER_PASSWORD_PATTERN)
    private String password;

    @NotBlank(message = MEMBER_NAME_REQUIRED)
    @Size(min = 2, max = 20, message = MEMBER_NAME_SIZE)
    private String name;

    @NotBlank(message = MEMBER_TEL_REQUIRED)
    @Pattern(regexp = "^01[0-9]-?\\\\d{4}-?\\\\d{4}$", message = MEMBER_TEL_PATTERN)
    private String tel;

    @NotBlank(message = MEMBER_EMAIL_REQUIRED)
    @Email(message = MEMBER_EMAIL_PATTERN)
    private String email;
}
