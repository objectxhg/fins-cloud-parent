package com.fins.cloud.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * fins-cloud 系统管理业务模块入口。
 * <p>业务纯净(SPEC §3):不含任何安全框架,用户元数据由网关透传至请求头,
 * 由 common 的 {@code UserContextInterceptor} 解析后通过 {@code UserContextHolder} 提供。</p>
 */
@SpringBootApplication
@EnableDiscoveryClient
@MapperScan("com.fins.cloud.system.mapper")
public class FinsSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinsSystemApplication.class, args);
    }
}
