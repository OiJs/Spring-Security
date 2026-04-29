package com.nhnacademy.securityexerise.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationFailureHandler implements AuthenticationFailureHandler {

    private final RedisTemplate<String, Object> redisTemplate;
    private static final String FAILURE_KEY_PREFIX = "login_fail:";
    private static final Long MAX_FAILURE_COUNT = 5L;

    @Override
    public void onAuthenticationFailure(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
            throws IOException, ServletException {

        String userId = request.getParameter("id");
        String key = FAILURE_KEY_PREFIX + userId;

        Long failCount = redisTemplate.opsForValue().increment(key);

        if(failCount >= MAX_FAILURE_COUNT) {
            System.out.println("계정 잠금 처리 필요");
        } else if (failCount >= 3) {
            System.out.println("로그인 실패 id: " + userId + " 실패횟수: " + failCount);
        }


        //TODO
        response.sendRedirect("/auth/login?error=true");
    }
}