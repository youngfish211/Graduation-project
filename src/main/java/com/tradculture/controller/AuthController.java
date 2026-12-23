package com.tradculture.controller;

import com.tradculture.common.Result;
import com.tradculture.dto.LoginRequest;
import com.tradculture.dto.RefreshTokenRequest;
import com.tradculture.dto.RegisterRequest;
import com.tradculture.service.AuthService;
import com.tradculture.vo.LoginVO;
import com.tradculture.vo.UserInfoVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证接口：登录、注册、刷新令牌、当前用户、退出。
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@Tag(name = "认证授权")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "登录")
    public Result<LoginVO> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }

    @PostMapping("/register")
    @Operation(summary = "注册")
    public Result<Void> register(@Valid @RequestBody RegisterRequest request) {
        authService.register(request);
        return Result.success();
    }

    @PostMapping("/refresh")
    @Operation(summary = "刷新令牌")
    public Result<LoginVO> refresh(@Valid @RequestBody RefreshTokenRequest request) {
        return Result.success(authService.refresh(request.getRefreshToken()));
    }

    @GetMapping("/me")
    @Operation(summary = "获取当前登录用户信息")
    public Result<UserInfoVO> me() {
        return Result.success(authService.currentUser());
    }

    @PostMapping("/logout")
    @Operation(summary = "退出登录")
    public Result<Void> logout() {
        authService.logout();
        return Result.success();
    }
}
