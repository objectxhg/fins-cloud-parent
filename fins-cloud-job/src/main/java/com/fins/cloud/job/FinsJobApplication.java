package com.fins.cloud.job;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * fins-cloud 任务调度执行器入口(XXL-JOB)。
 * <p>业务纯净(SPEC §3):不含安全框架,仅为 XXL-JOB 调度中心提供执行器与任务 handler。</p>
 */
@SpringBootApplication
@EnableDiscoveryClient
public class FinsJobApplication {

    public static void main(String[] args) {
        SpringApplication.run(FinsJobApplication.class, args);
    }
}
