package com.nhnacademy.securityexerise.handler;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CustomAuthenticationSuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    private final RedisTemplate<String, Object> redisTemplate;
    private static final String FAILURE_KEY_PREFIX = "login_fail:";
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication)
            throws IOException, ServletException {
        // 로그인 성공 시 추가 작업을 수행하는 로직
        String userId = request.getParameter("id");
        String key = FAILURE_KEY_PREFIX + userId;

        Long failCount = Long.valueOf(redisTemplate.opsForValue().get(key).toString());

        if(failCount <= 3) {
            redisTemplate.delete(key);
            System.out.println("실패 횟수 3회 미만 0으로 초기화");
        }


        super.onAuthenticationSuccess(request, response, authentication);
       
    }
}