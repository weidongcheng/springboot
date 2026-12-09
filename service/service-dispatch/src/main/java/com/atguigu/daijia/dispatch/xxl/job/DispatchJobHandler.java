package com.atguigu.daijia.dispatch.xxl.job;

import com.xxl.job.core.handler.annotation.XxlJob;
import org.springframework.stereotype.Component;

/**
 * @author wdc。
 * @date 2026/11/25 12:15。
 */
@Component
public class DispatchJobHandler {

    @XxlJob("firstJobHandler")
    public void firstJobHandler(){
        System.out.println("xxl-job项目集成测试");
    }
}
