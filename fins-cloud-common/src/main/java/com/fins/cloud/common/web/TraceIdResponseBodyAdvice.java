package com.fins.cloud.common.web;

import com.fins.cloud.common.api.Result;
import org.slf4j.MDC;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

/**
 * 在响应写出前,将 Sleuth MDC 中的 traceId 回填到 {@link Result#setTraceId(String)}。
 * <p>Sleuth 默认 MDC 键为 "traceId"(SPEC §4),保证前端可凭 traceId 串联日志。</p>
 * 仅 Servlet/Web MVC 环境激活。
 */
@RestControllerAdvice
@ConditionalOnWebApplication(type = ConditionalOnWebApplication.Type.SERVLET)
public class TraceIdResponseBodyAdvice implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class converterType) {
        return Result.class.isAssignableFrom(returnType.getParameterType());
    }

    @Override
    public Object beforeBodyWrite(Object body, MethodParameter returnType, MediaType selectedContentType,
                                  Class selectedConverterType, ServerHttpRequest request,
                                  ServerHttpResponse response) {
        if (body instanceof Result) {
            Result<?> result = (Result<?>) body;
            if (result.getTraceId() == null || result.getTraceId().isEmpty()) {
                result.setTraceId(MDC.get("traceId"));
            }
        }
        return body;
    }
}
