package com.fins.cloud.gateway.config;

import cn.dev33.satoken.reactor.filter.SaReactorFilter;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import cn.dev33.satoken.util.SaResult;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Sa-Token 网关鉴权配置(SPEC §3)。
 * <p>使用 {@link SaReactorFilter} 在 Reactor 链路中拦截所有路由,
 * 通过 {@link SaRouter} 进行路由匹配:除登录、健康检查等白名单外,其余均需登录。</p>
 */
@Configuration
public class SaTokenConfig {

    /** 白名单:无需鉴权的路径。 */
    private static final String[] WHITELIST = {
            "/auth/login",
            "/auth/captcha",
            "/actuator/**",
            "/favicon.ico"
    };

    @Bean
    public SaReactorFilter saReactorFilter() {
        return new SaReactorFilter()
                // 拦截全部,再按白名单放行
                .addInclude("/**")
                .addExclude("/favicon.ico")
                .setAuth(obj -> {
                    SaRouter.match("/**")
                            .notMatch(WHITELIST)
                            .check(r -> StpUtil.checkLogin());
                })
                .setError(e -> SaResult.error(e.getMessage()));
    }
}
