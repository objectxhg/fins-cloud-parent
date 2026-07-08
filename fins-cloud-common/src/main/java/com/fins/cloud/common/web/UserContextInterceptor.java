package com.fins.cloud.common.web;

import com.fins.cloud.common.constant.CommonConstants;
import com.fins.cloud.common.context.UserContext;
import com.fins.cloud.common.context.UserContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * 用户上下文拦截器:从网关注入的请求头解析用户元数据(SPEC §3),
 * 置入 {@link UserContextHolder},业务层据此获得"当前用户"。
 * 业务子服务无需引入任何安全框架即可拿到鉴权结果。
 */
@Slf4j
@Component
public class UserContextInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        UserContext context = new UserContext();
        context.setUserId(request.getHeader(CommonConstants.HEADER_USER_ID));
        context.setUsername(request.getHeader(CommonConstants.HEADER_USERNAME));
        context.setRoles(UserContext.parseRoles(request.getHeader(CommonConstants.HEADER_ROLES)));
        UserContextHolder.set(context);
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        UserContextHolder.clear();
    }
}
