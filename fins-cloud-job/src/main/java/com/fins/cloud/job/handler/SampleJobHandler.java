package com.fins.cloud.job.handler;

import com.xxl.job.core.context.XxlJobHelper;
import com.xxl.job.core.handler.annotation.XxlJob;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * 示例任务 handler。在 XXL-JOB 调度中心以 JobHandler 名称 "demoJobHandler" 触发。
 */
@Slf4j
@Component
public class SampleJobHandler {

    /**
     * 基础演示任务。
     */
    @XxlJob("demoJobHandler")
    public void demoJobHandler() {
        log.info("XXL-JOB demoJobHandler 执行开始");
        // TODO: 接入实际业务逻辑
        log.info("XXL-JOB demoJobHandler 执行结束");
    }

    @XxlJob("xhgDemo")
    public void xhgDemo() throws Exception {
        log.info("XXL-JOB, Hello World.");
        for (int i = 0; i < 5; i++) {
            log.info("beat at:" + i);
            TimeUnit.SECONDS.sleep(2);         }
    }

}
