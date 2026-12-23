package com.tradculture.security;

/**
 * 当前请求的登录用户上下文（基于 ThreadLocal）。
 */
public final class UserContext {

    private static final ThreadLocal<LoginUser> HOLDER = new ThreadLocal<>();

    private UserContext() {
    }

    public static void set(LoginUser user) {
        HOLDER.set(user);
    }

    public static LoginUser get() {
        return HOLDER.get();
    }

    public static Long getUserId() {
        LoginUser user = HOLDER.get();
        return user != null ? user.getUserId() : null;
    }

    public static String getUsername() {
        LoginUser user = HOLDER.get();
        return user != null ? user.getUsername() : null;
    }

    public static void clear() {
        HOLDER.remove();
    }
}
