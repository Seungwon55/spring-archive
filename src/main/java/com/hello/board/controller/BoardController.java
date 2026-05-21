package com.hello.board.controller;

import com.hello.board.dto.request.BoardRequest;
import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardDetailResponse;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.dto.response.MemberResponse;
import com.hello.board.response.ApiResponse;
import com.hello.board.response.PageResponse;
import com.hello.board.service.BoardService;
import com.hello.board.util.SessionManager;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.hello.board.util.MessageKeys.*;

@RestController
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {

    private final BoardService boardService;
    private final SessionManager sessionManager;
    private final MessageSourceAccessor messageSourceAccessor;

    /* 게시물 목록 조회 */
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<BoardResponse>>> boardList(
            @ModelAttribute SearchCondition sc
    ) {
        PageResponse<BoardResponse> boardList = boardService.getBoardList(sc);

        String message = messageSourceAccessor.getMessage(BOARD_LIST_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, boardList));
    }

    /* bno 통한 게시글, 해당 댓글 목록 조회 */
    @GetMapping("/{bno}")
    public ResponseEntity<ApiResponse<BoardDetailResponse>> boardDetail(
            @PathVariable Integer bno,
            @RequestParam(defaultValue = "1") int page,
            HttpServletRequest request
    ) {
        String clientIp = request != null ? request.getRemoteAddr() : "UnKnown";
        BoardDetailResponse boardDetail = boardService.getBoardDetailByBno(bno, page, clientIp);

        String message = messageSourceAccessor.getMessage(BOARD_DETAIL_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message, boardDetail));
    }

    /* 게시물 작성 */
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createBoard(
            @ModelAttribute BoardRequest boardRequest,
            HttpSession session
    ) {
        Integer sessionInfo = sessionManager.getSessionInfo(session);
        boardService.createBoard(boardRequest, sessionInfo);

        String message = messageSourceAccessor.getMessage(BOARD_CREATE_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.CREATED, message));
    }

    /* 게시물 삭제 */
    @DeleteMapping("/{bno}")
    public ResponseEntity<ApiResponse<Void>> deleteBoard(
            @PathVariable Integer bno,
            HttpSession session
    ) {
        Integer sessionInfo = sessionManager.getSessionInfo(session);
        boardService.deleteBoard(bno, sessionInfo);

        String message = messageSourceAccessor.getMessage(BOARD_DELETE_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message));
    }

    /* 게시물 수정 */
    @PutMapping("/{bno}")
    public ResponseEntity<ApiResponse<Void>> updateBoard(
            @PathVariable Integer bno,
            @ModelAttribute BoardRequest boardRequest,
            HttpSession session
    ) {
        Integer sessionInfo = sessionManager.getSessionInfo(session);
        boardService.updateBoard(bno, sessionInfo, boardRequest);

        String message = messageSourceAccessor.getMessage(BOARD_UPDATE_SUCCESS);

        return ResponseEntity.ok(ApiResponse.success(HttpStatus.OK, message));
    }
}
