package com.tradculture.security;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JWT 相关配置。
 */
@Data
@Component
@ConfigurationProperties(prefix = "tradculture.jwt")
public class JwtProperties {

    /**
     * 签名密钥。
     */
    private String secret;

    /**
     * 访问令牌有效期（毫秒）。
     */
    private Long accessTokenExpire = 1800000L;

    /**
     * 刷新令牌有效期（毫秒）。
     */
    private Long refreshTokenExpire = 604800000L;

    /**
     * 令牌请求头名称。
     */
    private String header = "Authorization";

    /**
     * 令牌前缀。
     */
    private String tokenPrefix = "Bearer ";
}
