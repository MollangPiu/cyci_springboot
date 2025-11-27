package kr.soft.study.config.interceptor;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 로그인 유효성 검사
 */
@Slf4j
@Component
public class LoginInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request
                        , HttpServletResponse response
                        , Object handler) throws Exception {

        log.info("Login preHandle");
        //true : 성공, false: 실패
        
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request
            , HttpServletResponse response
            , Object handler
            , @Nullable Exception ex) throws Exception {

        log.info("Login Interceptor AfterComplateion");
    }
}
