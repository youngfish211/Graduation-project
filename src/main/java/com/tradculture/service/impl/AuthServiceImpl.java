package com.tradculture.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.tradculture.common.ResultCode;
import com.tradculture.common.exception.BusinessException;
import com.tradculture.dao.sys.SysRoleDao;
import com.tradculture.dao.sys.SysUserDao;
import com.tradculture.dao.sys.SysUserRoleDao;
import com.tradculture.dto.LoginRequest;
import com.tradculture.dto.RegisterRequest;
import com.tradculture.entity.sys.SysRole;
import com.tradculture.entity.sys.SysUser;
import com.tradculture.entity.sys.SysUserRole;
import com.tradculture.security.JwtProperties;
import com.tradculture.security.JwtUtil;
import com.tradculture.security.LoginUser;
import com.tradculture.security.UserContext;
import com.tradculture.service.AuthService;
import com.tradculture.vo.LoginVO;
import com.tradculture.vo.UserInfoVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 认证服务实现。
 */
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    /**
     * 注册用户默认角色编码。
     */
    private static final String DEFAULT_ROLE_CODE = "USER";

    private final SysUserDao sysUserDao;
    private final SysRoleDao sysRoleDao;
    private final SysUserRoleDao sysUserRoleDao;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final JwtProperties jwtProperties;

    @Override
    public LoginVO login(LoginRequest request) {
        SysUser user = sysUserDao.getByUsername(request.getUsername());
        if (user == null || !passwordEncoder.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException("用户名或密码错误");
        }
        if (user.getStatus() != null && user.getStatus() == 0) {
            throw new BusinessException("账号已被禁用，请联系管理员");
        }

        List<String> roles = loadRoleCodes(user.getId());
        LoginUser loginUser = new LoginUser(user.getId(), user.getUsername(), roles);

        // 更新最后登录时间
        SysUser update = new SysUser();
        update.setId(user.getId());
        update.setLastLoginAt(LocalDateTime.now());
        sysUserDao.updateById(update);

        return buildLoginVO(loginUser,
                LoginUserSnapshot.of(user, roles));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void register(RegisterRequest request) {
        if (sysUserDao.getByUsername(request.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        if (request.getEmail() != null && sysUserDao.getByEmail(request.getEmail()) != null) {
            throw new BusinessException("邮箱已被注册");
        }
        if (request.getPhone() != null && sysUserDao.getByPhone(request.getPhone()) != null) {
            throw new BusinessException("手机号已被注册");
        }

        SysUser user = SysUser.builder()
                .username(request.getUsername())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .email(request.getEmail())
                .phone(request.getPhone())
                .status(1)
                .build();
        sysUserDao.save(user);

        // 分配默认角色
        SysRole role = sysRoleDao.getOne(new LambdaQueryWrapper<SysRole>()
                .eq(SysRole::getRoleCode, DEFAULT_ROLE_CODE), false);
        if (role != null) {
            SysUserRole userRole = SysUserRole.builder()
                    .userId(user.getId())
                    .roleId(role.getId())
                    .build();
            sysUserRoleDao.save(userRole);
        }
    }

    @Override
    public LoginVO refresh(String refreshToken) {
        if (!jwtUtil.isType(refreshToken, JwtUtil.TYPE_REFRESH)) {
            throw new BusinessException(ResultCode.UNAUTHORIZED.getCode(), "刷新令牌无效");
        }
        LoginUser loginUser = jwtUtil.parseLoginUser(refreshToken);
        if (loginUser == null || loginUser.getUserId() == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        SysUser user = sysUserDao.getById(loginUser.getUserId());
        if (user == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        List<String> roles = loadRoleCodes(user.getId());
        LoginUser refreshed = new LoginUser(user.getId(), user.getUsername(), roles);
        return buildLoginVO(refreshed, LoginUserSnapshot.of(user, roles));
    }

    @Override
    public UserInfoVO currentUser() {
        Long userId = UserContext.getUserId();
        if (userId == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        SysUser user = sysUserDao.getById(userId);
        if (user == null) {
            throw new BusinessException(ResultCode.UNAUTHORIZED);
        }
        return UserInfoVO.builder()
                .userId(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .phone(user.getPhone())
                .roles(loadRoleCodes(user.getId()))
                .build();
    }

    @Override
    public void logout() {
        // JWT 无状态，退出登录由客户端丢弃令牌；如需服务端强制失效可引入黑名单缓存
        UserContext.clear();
    }

    private List<String> loadRoleCodes(Long userId) {
        List<SysUserRole> userRoles = sysUserRoleDao.listByUserId(userId);
        if (userRoles.isEmpty()) {
            return Collections.emptyList();
        }
        List<Long> roleIds = userRoles.stream()
                .map(SysUserRole::getRoleId)
                .collect(Collectors.toList());
        List<SysRole> roles = sysRoleDao.listByIds(roleIds);
        return roles.stream().map(SysRole::getRoleCode).collect(Collectors.toList());
    }

    private LoginVO buildLoginVO(LoginUser loginUser, LoginUserSnapshot snapshot) {
        String accessToken = jwtUtil.createAccessToken(loginUser);
        String refreshToken = jwtUtil.createRefreshToken(loginUser);
        return LoginVO.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .tokenType("Bearer")
                .expiresIn(jwtProperties.getAccessTokenExpire())
                .userInfo(snapshot.toVO())
                .build();
    }

    /**
     * 登录用户快照，用于组装返回信息。
     */
    private record LoginUserSnapshot(Long userId, String username, String email,
                                     String phone, List<String> roles) {

        static LoginUserSnapshot of(SysUser user, List<String> roles) {
            return new LoginUserSnapshot(user.getId(), user.getUsername(),
                    user.getEmail(), user.getPhone(), roles);
        }

        UserInfoVO toVO() {
            return UserInfoVO.builder()
                    .userId(userId)
                    .username(username)
                    .email(email)
                    .phone(phone)
                    .roles(roles)
                    .build();
        }
    }
}
