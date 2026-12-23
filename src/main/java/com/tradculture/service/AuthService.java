package com.tradculture.service;

import com.tradculture.dto.LoginRequest;
import com.tradculture.dto.RegisterRequest;
import com.tradculture.vo.LoginVO;
import com.tradculture.vo.UserInfoVO;

/**
 * 认证服务。
 */
public interface AuthService {

    /**
     * 登录。
     */
    LoginVO login(LoginRequest request);

    /**
     * 注册。
     */
    void register(RegisterRequest request);

    /**
     * 刷新令牌。
     */
    LoginVO refresh(String refreshToken);

    /**
     * 获取当前登录用户信息。
     */
    UserInfoVO currentUser();

    /**
     * 退出登录。
     */
    void logout();
}
