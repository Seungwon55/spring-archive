package com.hello.board.service;

import com.hello.board.dto.request.BoardRequest;
import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardDetailResponse;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.response.PageResponse;

public interface BoardService {

    /* 게시물 목록 조회 */
    PageResponse<BoardResponse> getBoardList(SearchCondition sc);

    /* bno 통한 게시글, 해당 댓글 목록 조회 */
    BoardDetailResponse getBoardDetailByBno(Integer bno, int page, String clientIp);

    /* 게시물 생성 */
    void createBoard(BoardRequest boardRequest, Integer memberId);

    /* 게시물 삭제 */
    void deleteBoard(Integer bno, Integer memberId);

    /* 게시물 수정 */
    void updateBoard(Integer bno, Integer memberId, BoardRequest boardRequest);
}
