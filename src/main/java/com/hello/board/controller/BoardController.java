package com.hello.board.controller;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.response.ApiResponse;
import com.hello.board.response.PageResponse;
import com.hello.board.service.BoardService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;

    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BoardResponse>>> boardList(
            @ModelAttribute SearchCondition sc
    ) {
        PageResponse<BoardResponse> boardList = boardService.getBoardList(sc);

        String message = "게시물 리스트 조회 성공";

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, boardList));
    }
}
