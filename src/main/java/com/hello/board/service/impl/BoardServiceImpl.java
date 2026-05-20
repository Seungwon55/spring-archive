package com.hello.board.service.impl;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardDetailResponse;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.dto.response.CommentResponse;
import com.hello.board.repository.BoardRepository;
import com.hello.board.repository.CommentRepository;
import com.hello.board.response.PageResponse;
import com.hello.board.service.BoardService;
import com.hello.board.util.ViewTracker;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;
    private final ViewTracker viewTracker;

    private static final int BOARD_SIZE = 10; // 한 페이지 게시물 개수
    private static final int COMMENT_SIZE = 7;

    /* 게시물 목록 조회 */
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

    /* bno 통한 게시글, 해당 댓글 목록 조회 */
    @Override
    @Transactional
    public BoardDetailResponse getBoardDetailByBno(Integer bno, int page, String clientIp) {

        // 게시물 조회수 증가
        if (viewTracker.canIncreaseView(bno, clientIp))
            boardRepository.increaseViewCnt(bno);

        // 게시물 조회
        BoardResponse boardResponse = boardRepository.findBoardByBno(bno);

        // 댓글 목록 조회
        Pageable pageable = PageRequest.of(page - 1, COMMENT_SIZE);
        Page<CommentResponse> commentList = commentRepository.findCommentList(bno, pageable);

        // 게시물과 해당 댓글 목록 반환
        return BoardDetailResponse.getBoardDetailResponse(boardResponse, commentList);
    }
}
