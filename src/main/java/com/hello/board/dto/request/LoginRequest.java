package com.hello.board.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import static com.hello.board.util.MessageKeys.*;

@Getter @ToString
@AllArgsConstructor
public class LoginRequest {

    @NotBlank(message = MEMBER_LOGINID_REQUIRED)
    private String loginId;

    @NotBlank(message = MEMBER_PASSWORD_REQUIRED)
    private String password;

    private boolean rememberId;
}
