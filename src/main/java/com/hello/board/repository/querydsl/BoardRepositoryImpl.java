package com.hello.board.repository.querydsl;

import com.hello.board.dto.request.SearchCondition;
import com.hello.board.dto.response.BoardResponse;
import com.hello.board.error.exception.InvalidOptionException;
import com.querydsl.core.types.Projections;
import com.querydsl.core.types.dsl.BooleanExpression;
import com.querydsl.jpa.impl.JPAQuery;
import com.querydsl.jpa.impl.JPAQueryFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.support.PageableExecutionUtils;
import org.springframework.stereotype.Repository;
import java.util.List;

import static com.hello.board.entity.QBoard.board;

@Repository
@RequiredArgsConstructor
public class BoardRepositoryImpl implements BoardRepositoryCustom {

    private final JPAQueryFactory jpaQueryFactory;

    /* 검색 조건에 따른 게시물 리스트 조회 */
    @Override
    public Page<BoardResponse> findBoardListBySc(SearchCondition sc, Pageable pageable) {

        // 수행 결과
        List<BoardResponse> content = jpaQueryFactory.select(Projections.constructor(BoardResponse.class, board.bno, board.title, board.member.name, board.regDate, board.viewCnt))
                .from(board)
                .where(searchCondition(sc.getOption(), sc.getKeyword()))
                .offset(pageable.getOffset())
                .limit(pageable.getPageSize())
                .orderBy(board.bno.desc())
                .fetch();

        // 조건에 맞는 게시물 개수
        JPAQuery<Long> countQuery = jpaQueryFactory.select(board.count())
                .from(board)
                .where(searchCondition(sc.getOption(), sc.getKeyword()));

        return PageableExecutionUtils.getPage(content, pageable, countQuery::fetchOne);
    }

    /* 검색 조건 적용하는 BooleanExpression 생성 메서드 */
    private BooleanExpression searchCondition(String option, String keyword) {

        return switch (option) {
            case "title" ->
                board.title.contains(keyword);
            case "content" ->
                board.content.contains(keyword);
            case "all" ->
                board.title.contains(keyword)
                        .or(board.content.contains(keyword));
            default -> throw new InvalidOptionException(option);
        };
    }
}
