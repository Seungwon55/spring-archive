package com.hello.board.util;

import com.hello.board.error.exception.LoginRequiredException;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

@Component
public class SessionManager {

    public static final String LOGIN_MEMBER_ID = "loginMember";

    /* 로그인 */
    public void login(HttpSession session, Integer memberId) {
        session.setAttribute(LOGIN_MEMBER_ID, memberId);
    }

    /* 세션 정보 추출 */
    public Integer getSessionInfo(HttpSession session) {
        return (Integer) session.getAttribute(LOGIN_MEMBER_ID);
    }

    /* 로그아웃 */
    public void logout(HttpSession session) {
        // 로그인 되어 있지 않을 때 예외 발생
        if (!isLogin(session))
            throw new LoginRequiredException();

        session.invalidate();
    }

    /* 로그인 여부 확인 */
    public boolean isLogin(HttpSession session) {
        return getSessionInfo(session) != null;
    }
}
