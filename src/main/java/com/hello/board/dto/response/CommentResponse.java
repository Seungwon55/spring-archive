package com.hello.board.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;

@Getter @ToString
@AllArgsConstructor
public class CommentResponse {

    private Integer cno;
    private String content;
    private String memberName;
    private LocalDateTime regDate;
}
