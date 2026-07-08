package com.fins.cloud.common.constant;

/**
 * 全局常量。网关在请求头中注入的元数据键名(SPEC §3),业务服务据此提取用户上下文。
 */
public final class CommonConstants {

    private CommonConstants() {}

    /** 网关注入:用户ID。 */
    public static final String HEADER_USER_ID = "X-User-Id";
    /** 网关注入:用户名。 */
    public static final String HEADER_USERNAME = "X-Username";
    /** 网关注入:角色,逗号分隔。 */
    public static final String HEADER_ROLES = "X-Roles";

    /** 默认分页页码。 */
    public static final int DEFAULT_PAGE_NUM = 1;
    /** 默认分页大小。 */
    public static final int DEFAULT_PAGE_SIZE = 10;
}
