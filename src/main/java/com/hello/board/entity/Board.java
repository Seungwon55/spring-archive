package com.hello.board.entity;

import com.hello.board.dto.request.BoardRequest;
import com.hello.board.error.exception.BoardAccessDeniedException;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @ToString
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Board {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bno;

    @Column(nullable = false, length = 50)
    private String title;

    @Column(length = 200)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime regDate;

    @Column(nullable = false)
    private int viewCnt;

    @OneToMany(mappedBy = "board")
    private List<Comment> commentList = new ArrayList<>();

    @Builder
    public Board(String title, String content, Member member) {
        this.title = title;
        this.content = content;
        this.member = member;
    }

    /* 연관 관계 편의 메서드 */
    public void setMember(Member member) {
        this.member = member;

        List<Board> boardList = member.getBoardList();
        if (!boardList.contains(this))
            boardList.add(this);
    }

    /* 해당 회원 검증 */
    public void validateOwner(Integer loginMemberId) {
        if (!this.member.getMemberId().equals(loginMemberId))
            throw new BoardAccessDeniedException(this.member.getMemberId(), loginMemberId);
    }

    /* 회원 정보 수정 */
    public void update(BoardRequest boardRequest) {
        this.title = boardRequest.getTitle();
        this.content = boardRequest.getContent();
    }
}
