package com.tradculture.security;

import com.tradculture.common.ResultCode;
import com.tradculture.common.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * 登录鉴权拦截器：校验访问令牌并写入用户上下文。
 */
@Component
@RequiredArgsConstructor
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtUtil jwtUtil;
    private final JwtProperties jwtProperties;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 放行预检请求
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        String header = request.getHeader(jwtProperties.getHeader());
        // 兼容双 Token 头：Authorization / token
        if (header == null || header.isBlank()) {
            header = request.getHeader("token");
        }
        String token = jwtUtil.resolveToken(header);
        if (token == null || token.isBlank()) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        if (!jwtUtil.isType(token, JwtUtil.TYPE_ACCESS)) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        LoginUser user = jwtUtil.parseLoginUser(token);
        if (user == null || user.getUserId() == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }

        UserContext.set(user);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        UserContext.clear();
    }
}
