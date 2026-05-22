package com.hello.board.repository.querydsl;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface BoardRepositoryCustom {

    /* 검색 조건에 따른 게시물 리스트 조회 */
    Page<BoardResponse> findBoardListBySc(SearchCondition sc, Pageable pageable);
}
