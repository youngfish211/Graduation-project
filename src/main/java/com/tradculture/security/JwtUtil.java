package com.tradculture.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * JWT 令牌工具类。
 */
@Component
@RequiredArgsConstructor
public class JwtUtil {

    public static final String TYPE_ACCESS = "access";
    public static final String TYPE_REFRESH = "refresh";

    private static final String CLAIM_USER_ID = "uid";
    private static final String CLAIM_USERNAME = "username";
    private static final String CLAIM_ROLES = "roles";
    private static final String CLAIM_TYPE = "type";

    private final JwtProperties jwtProperties;

    private SecretKey secretKey;

    @PostConstruct
    public void init() {
        this.secretKey = Keys.hmacShaKeyFor(
                jwtProperties.getSecret().getBytes(StandardCharsets.UTF_8));
    }

    /**
     * 生成访问令牌。
     */
    public String createAccessToken(LoginUser user) {
        return buildToken(user, TYPE_ACCESS, jwtProperties.getAccessTokenExpire());
    }

    /**
     * 生成刷新令牌。
     */
    public String createRefreshToken(LoginUser user) {
        return buildToken(user, TYPE_REFRESH, jwtProperties.getRefreshTokenExpire());
    }

    private String buildToken(LoginUser user, String type, Long expireMillis) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + expireMillis);
        return Jwts.builder()
                .subject(String.valueOf(user.getUserId()))
                .claim(CLAIM_USER_ID, user.getUserId())
                .claim(CLAIM_USERNAME, user.getUsername())
                .claim(CLAIM_ROLES, user.getRoles())
                .claim(CLAIM_TYPE, type)
                .issuedAt(now)
                .expiration(expiry)
                .signWith(secretKey)
                .compact();
    }

    /**
     * 解析令牌，失败返回 null。
     */
    public Claims parse(String token) {
        try {
            return Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * 从令牌中还原登录用户信息。
     */
    @SuppressWarnings("unchecked")
    public LoginUser parseLoginUser(String token) {
        Claims claims = parse(token);
        if (claims == null) {
            return null;
        }
        Object uid = claims.get(CLAIM_USER_ID);
        Long userId = uid == null ? null : Long.valueOf(String.valueOf(uid));
        String username = claims.get(CLAIM_USERNAME, String.class);
        List<String> roles = claims.get(CLAIM_ROLES, List.class);
        return new LoginUser(userId, username, roles);
    }

    /**
     * 校验令牌类型是否匹配。
     */
    public boolean isType(String token, String expectedType) {
        Claims claims = parse(token);
        if (claims == null) {
            return false;
        }
        return expectedType.equals(claims.get(CLAIM_TYPE, String.class));
    }

    /**
     * 提取令牌类型。
     */
    public String getType(String token) {
        Claims claims = parse(token);
        return claims == null ? null : claims.get(CLAIM_TYPE, String.class);
    }

    /**
     * 去掉前缀。
     */
    public String resolveToken(String header) {
        if (header == null || header.isBlank()) {
            return null;
        }
        String prefix = jwtProperties.getTokenPrefix();
        if (prefix != null && !prefix.isBlank() && header.startsWith(prefix)) {
            return header.substring(prefix.length());
        }
        return header;
    }

    /**
     * 令牌剩余有效期（毫秒），已失效返回 0。
     */
    public long getRemaining(String token) {
        Claims claims = parse(token);
        if (claims == null || claims.getExpiration() == null) {
            return 0L;
        }
        long remain = claims.getExpiration().getTime() - System.currentTimeMillis();
        return Math.max(remain, 0L);
    }

    /**
     * 附加自定义声明（预留扩展）。
     */
    public Map<String, Object> extraClaims(String token) {
        Claims claims = parse(token);
        return claims == null ? Map.of() : claims;
    }
}
