package com.hello.board.repository;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.entity.Board;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BoardRepository extends JpaRepository<Board, Integer> {

    /* 게시물 리스트 조회 */
    @Query(value = """
    SELECT new com.hello.board.dto.response.BoardResponse(
        b.bno, b.title, b.member.name, b.regDate, b.viewCnt
    )
    FROM Board b
    ORDER BY b.bno DESC
""")
    Page<BoardResponse> findBoardList(Pageable pageable);

    /* 검색 조건에 따른 게시물 리스트 조회 */
    // ########################################## 구현 안 함
    @Query(value = """
    SELECT new com.hello.board.dto.response.BoardResponse(
        b.bno, b.title, b.member.name, b.regDate, b.viewCnt
    )
    FROM Board b
""")
    Page<BoardResponse> findBoardListBySc(@Param("sc") SearchCondition sc, Pageable pageable);

    /* bno 통한 특정 게시물 조회 */
    Optional<Board> findByBno(Integer bno);

    /* 게시물 조회 시 조회 수 증가 */
    @Modifying(
            flushAutomatically = true, // 실행 전 영속성 컨텍스트 DB에 반영
            clearAutomatically = true  // 실행 후 영속성 컨텍스트 초기화
    )
    @Query(value = """
    UPDATE Board b
    SET b.viewCnt = b.viewCnt + 1
    WHERE b.bno = :bno
""")
    void increaseViewCnt(@Param("bno") Integer bno);
}
