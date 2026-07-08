package com.fins.cloud.common.config;

import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

/**
 * fins-cloud-common 自动装配入口。
 * <p>各服务主类位于 {@code com.fins.cloud.<module>} 子包,默认不会扫描到 common;
 * 通过 spring.factories 注册本类,以 {@link ComponentScan} 统一装载 common 下的 Bean。
 * Web 专属 Bean(ExceptionHandler / WebMvcConfigurer / ResponseBodyAdvice)
 * 受 {@code @ConditionalOnWebApplication(SERVLET)} 守卫,网关(WebFlux)不会触发。</p>
 */
@Configuration
@ComponentScan(basePackages = "com.fins.cloud.common")
@ConditionalOnClass(name = "org.springframework.context.annotation.Configuration")
public class FinsCommonAutoConfiguration {
}
