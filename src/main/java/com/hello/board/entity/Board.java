package com.hello.board.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.ToString;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter @ToString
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

    private LocalDateTime regDate;

    @Column(nullable = false)
    private int viewCnt;

    @OneToMany(mappedBy = "board")
    private List<Comment> commentList = new ArrayList<>();

    /* 연관 관계 편의 메서드 */
    public void setMember(Member member) {
        this.member = member;

        List<Board> boardList = member.getBoardList();
        if (!boardList.contains(this))
            boardList.add(this);
    }
}
