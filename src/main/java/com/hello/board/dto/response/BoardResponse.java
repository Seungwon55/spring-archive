package com.hello.board.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter @ToString
@AllArgsConstructor
@JsonPropertyOrder({"bno", "title", "memberName", "regDate", "viewCnt"})
public class BoardResponse {

    private Integer bno;
    private String title;
    @JsonIgnore
    private String content;
    private String memberName;
    private LocalDateTime regDate;
    private int viewCnt;

    public BoardResponse(Integer bno, String title, String memberName, LocalDateTime regDate, int viewCnt) {
        this.bno = bno;
        this.title = title;
        this.memberName = memberName;
        this.regDate = regDate;
        this.viewCnt = viewCnt;
    }
}
