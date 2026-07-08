package com.fins.cloud.common.context;

/**
 * 基于 ThreadLocal 的用户上下文持有器。
 * <p>由 {@code UserContextInterceptor} 在请求进入时设置、结束时清理;
 * 业务层通过 {@link #get()} 取得当前用户元数据,无需自行解析请求头。</p>
 */
public final class UserContextHolder {

    private static final ThreadLocal<UserContext> CONTEXT = new ThreadLocal<>();

    private UserContextHolder() {}

    public static void set(UserContext context) {
        CONTEXT.set(context);
    }

    public static UserContext get() {
        return CONTEXT.get();
    }

    /** 当前用户ID,未登录时返回 null。 */
    public static String getUserId() {
        UserContext ctx = CONTEXT.get();
        return ctx == null ? null : ctx.getUserId();
    }

    public static void clear() {
        CONTEXT.remove();
    }
}
