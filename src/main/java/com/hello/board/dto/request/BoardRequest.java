package com.hello.board.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

@Getter @ToString
@AllArgsConstructor
public class BoardRequest {

    private String title;
    private String content;
}
