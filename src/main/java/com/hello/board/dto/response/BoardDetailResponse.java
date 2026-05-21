package com.hello.board.dto.response;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.hello.board.entity.Board;
import com.hello.board.response.PageResponse;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;
import org.springframework.data.domain.Page;

import java.time.LocalDateTime;

@Getter @ToString
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@JsonPropertyOrder({"bno", "title", "content", "memberName", "regDate", "viewCnt", "boardCommentList"})
public class BoardDetailResponse {

    private Integer bno;
    private String title;
    private String content;
    private String memberName;
    private LocalDateTime regDate;
    private int viewCnt;
    private PageResponse<CommentResponse> boardCommentList;

    public static BoardDetailResponse getBoardDetailResponse(Board board, Page<CommentResponse> commentList) {
        return new BoardDetailResponse(
                board.getBno(),
                board.getTitle(),
                board.getContent(),
                board.getMember().getName(),
                board.getRegDate(),
                board.getViewCnt(),
                PageResponse.getPageResponse(commentList)
        );
    }
}
