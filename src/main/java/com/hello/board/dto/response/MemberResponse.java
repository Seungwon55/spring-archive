package com.hello.board.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter @ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class MemberResponse {

    @JsonIgnore
    private Integer memberId;
    private String loginId;
    private String name;

    public static MemberResponse getMemberResponse(Integer memberId, String loginId, String name) {
        return new MemberResponse(memberId, loginId, name);
    }
}
