package com.hello.board.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import static com.hello.board.util.MessageKeys.*;

@Getter @ToString
@AllArgsConstructor
public class BoardRequest {

    @NotBlank(message = BOARD_TITLE_REQUIRED)
    @Size(max = 100, message = BOARD_TITLE_SIZE)
    private String title;

    @NotBlank(message = BOARD_CONTENT_REQUIRED)
    @Size(max = 500, message = BOARD_CONTENT_SIZE)
    private String content;
}
