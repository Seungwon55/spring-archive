package com.hello.board.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.ToString;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@ToString
public class Comment {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cno;

    @Column(nullable = false, length = 100)
    private String content;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "member_id")
    private Member member;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bno")
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Board board;

    private LocalDateTime regDate;

    /* 연관 관계 편의 메서드*/
    public void setMember(Member member) {
        this.member = member;

        List<Comment> commentList = member.getCommentList();
        if (!commentList.contains(this))
            commentList.add(this);
    }

    public void setBoard(Board board) {
        this.board = board;

        List<Comment> commentList = board.getCommentList();
        if (!commentList.contains(this))
            commentList.add(this);
    }
}

