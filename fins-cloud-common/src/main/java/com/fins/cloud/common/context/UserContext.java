package com.fins.cloud.common.context;

import lombok.Data;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * 当前请求用户上下文。承载网关透传的元数据(SPEC §3)。
 */
@Data
public class UserContext implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userId;
    private String username;
    private List<String> roles;

    /**
     * 从逗号分隔的角色字符串构造角色列表。
     */
    public static List<String> parseRoles(String roles) {
        if (roles == null || roles.isEmpty()) {
            return Collections.emptyList();
        }
        return Arrays.asList(roles.split(","));
    }
}
