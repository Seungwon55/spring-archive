package com.hello.board.service.impl;

import com.hello.board.dto.request.BoardRequest;
import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardDetailResponse;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.dto.response.CommentResponse;
import com.hello.board.entity.Board;
import com.hello.board.entity.Member;
import com.hello.board.error.exception.BoardNotFoundException;
import com.hello.board.error.exception.LoginRequiredException;
import com.hello.board.error.exception.MemberNotFoundException;
import com.hello.board.repository.BoardRepository;
import com.hello.board.repository.CommentRepository;
import com.hello.board.repository.MemberRepository;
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
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class BoardServiceImpl implements BoardService {

    private final BoardRepository boardRepository;
    private final CommentRepository commentRepository;
    private final MemberRepository memberRepository;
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
        Board board = boardRepository.findByBno(bno)
                .orElseThrow(() -> new BoardNotFoundException(bno));


        // 댓글 목록 조회
        Pageable pageable = PageRequest.of(page - 1, COMMENT_SIZE);
        Page<CommentResponse> commentList = commentRepository.findCommentList(bno, pageable);

        // 게시물과 해당 댓글 목록 반환
        return BoardDetailResponse.getBoardDetailResponse(board, commentList);
    }

    /* 게시물 생성 */
    @Override
    @Transactional
    public void createBoard(BoardRequest boardRequest, Integer memberId) {
        // 로그인하지 않은 사용자 처리
        if (memberId == null)
            throw new LoginRequiredException();

        // 회원 조회
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new MemberNotFoundException(memberId));

        // 새로운 게시물 entity 생성
        Board board = Board.builder()
                .title(boardRequest.getTitle())
                .content(boardRequest.getContent())
                .member(member)
                .build();

        // 게시물 생성
        boardRepository.save(board);
    }

    /* 게시물 삭제 */
    @Override
    @Transactional
    public void deleteBoard(Integer bno, Integer memberId) {

        // bno 통한 board 조회
        Board board = boardRepository.findByBno(bno)
                .orElseThrow(() -> new BoardNotFoundException(bno));

        // 해당 게시물 작성자 일치 확인
        board.validateOwner(memberId);

        // 게시물 삭제
        boardRepository.delete(board);
    }

    /* 게시물 수정 */
    @Override
    @Transactional
    public void updateBoard(Integer bno, Integer memberId, BoardRequest boardRequest) {

        // board 조회
        Board board = boardRepository.findByBno(bno)
                .orElseThrow(() -> new BoardNotFoundException(bno));

        // 해당 게시물 작성자 일치 확인
        board.validateOwner(memberId);

        // 게시물 수정
        board.update(boardRequest);
    }
}
