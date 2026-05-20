package com.hello.board.service.impl;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.repository.BoardRepository;
import com.hello.board.response.PageResponse;
import com.hello.board.service.BoardService;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;

    private static final int BOARD_SIZE = 10; // 한 페이지 게시물 개수

    @Override
    public PageResponse<BoardResponse> getBoardList(SearchCondition sc) {
        Pageable pageable = PageRequest.of(sc.getPage() - 1, BOARD_SIZE);
        Page<BoardResponse> boardList;

        if (sc.isHasSearch()) // 검색 조건이 있을 때 별개의 메서드 호출
            boardList = boardRepository.findBoardListBySc(sc, pageable);
        else
            boardList = boardRepository.findBoardList(pageable);

        return PageResponse.getPageResponse(boardList);
    }
}
