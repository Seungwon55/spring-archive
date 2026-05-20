package com.hello.board.service;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.response.PageResponse;

public interface BoardService {

    PageResponse<BoardResponse> getBoardList(SearchCondition sc);
}
