package com.fins.cloud.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * fins-cloud 统一网关入口。
 * <p>独占 Sa-Token 鉴权(SPEC §3),解析 Token 后将用户元数据注入请求头,对内网服务无状态透传。</p>
 */
@SpringBootApplication
@EnableDiscoveryClient
public class FinsGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinsGatewayApplication.class, args);
    }
}
