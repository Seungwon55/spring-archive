package com.hello.board.repository;

import com.hello.board.dto.response.CommentResponse;
import com.hello.board.entity.Comment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CommentRepository extends JpaRepository<Comment, Integer> {

    /* 해당 게시물 댓글 리스트 조회 */
    @Query(value = """
    SELECT new com.hello.board.dto.response.CommentResponse(
        c.cno, c.content, c.member.name, c.regDate
    )
    FROM Comment c
    WHERE c.board.bno = :bno
""")
    Page<CommentResponse> findCommentList(@Param("bno") Integer bno, Pageable pageable);
}
