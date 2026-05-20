package com.hello.board.util;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class ViewTracker {

    private static final long VIEW_LIMIT_DURATION_MILLIS = 1000 * 60 * 60; // 1시간
    private static final Map<String, Long> viewMap = new ConcurrentHashMap<>();

    /* IP를 통한 조회수 증가 여부 확인 */
    public boolean canIncreaseView(Integer keyId, String clientIp) {
        String key = keyId + ":" + clientIp;
        long now = System.currentTimeMillis(); // 현재 시간
        Long lastViewTime = viewMap.get(key); // 최근 조회 시간

        // 접근 여부 및 소요 시간 확인
        if (lastViewTime == null || now - lastViewTime > VIEW_LIMIT_DURATION_MILLIS) {
            viewMap.put(key, now);
            return true;
        }

        return false;
    }
}
