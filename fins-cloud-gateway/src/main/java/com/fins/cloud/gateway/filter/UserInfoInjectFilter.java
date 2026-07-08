package com.fins.cloud.gateway.filter;

import cn.dev33.satoken.stp.StpUtil;
import com.fins.cloud.common.constant.CommonConstants;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.Arrays;
import java.util.Optional;

/**
 * 用户元数据注入过滤器(SPEC §3)。
 * <p>Sa-Token 鉴权通过后(运行于更早的 WebFilter 层),在此向下游请求头注入
 * {@code X-User-Id}/{@code X-Username}/{@code X-Roles},业务子服务据此获取当前用户,
 * 实现业务纯净——下游无需引入任何安全框架。</p>
 */
@Component
public class UserInfoInjectFilter implements GlobalFilter, Ordered {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 未登录请求(白名单)直接放行,不注入用户头
        if (!StpUtil.isLogin()) {
            return chain.filter(exchange);
        }

        Object loginId = StpUtil.getLoginIdDefaultNull();
        String userId = loginId == null ? "" : loginId.toString();
        String username = Optional.ofNullable(StpUtil.getSession().get("username"))
                .map(Object::toString).orElse("");

        ServerHttpRequest mutated = exchange.getRequest().mutate()
                .header(CommonConstants.HEADER_USER_ID, userId)
                .header(CommonConstants.HEADER_USERNAME, username)
                .header(CommonConstants.HEADER_ROLES, String.join(",",
                        Arrays.asList("user")))
                .build();

        return chain.filter(exchange.mutate().request(mutated).build());
    }

    /**
     * 在路由转发前执行,且晚于 Sa-Token 鉴权 WebFilter。
     */
    @Override
    public int getOrder() {
        return -100;
    }
}
