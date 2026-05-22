package com.hello.board.service.impl;

import com.hello.board.dto.request.LoginRequest;
import com.hello.board.dto.request.MemberRequest;
import com.hello.board.dto.response.MemberResponse;
import com.hello.board.entity.Member;
import com.hello.board.error.exception.LoginFailedException;
import com.hello.board.repository.MemberRepository;
import com.hello.board.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class MemberServiceImpl implements MemberService {

    private final MemberRepository memberRepository;

    /* 로그인 */
    @Override
    public MemberResponse login(LoginRequest loginRequest) {

        // 로그인 ID를 통한 회원 조회
        Member member = memberRepository.findMemberByLoginId(loginRequest.getLoginId())
                .orElseThrow(LoginFailedException::new);

        // 비밀번호 확인
        if (!Objects.equals(member.getPassword(), loginRequest.getPassword())) // ######### 시큐리티 변경
            throw new LoginFailedException();

        return MemberResponse.getMemberResponse(member.getMemberId(), member.getLoginId(), member.getName());
    }

    /* 회원 생성 */
    @Override
    @Transactional
    public void signup(MemberRequest memberRequest) {

        // 신규 회원 entity 생성
        Member member = Member.builder()
                .loginId(memberRequest.getLoginId())
                .password(memberRequest.getPassword())
                .name(memberRequest.getName())
                .tel(memberRequest.getTel())
                .email(memberRequest.getEmail())
                .build();

        // 회원 생성
        memberRepository.save(member);
    }
}
