package com.videoreach.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * VideoReach AI 业务中台单体应用入口
 * 统一加载 common 基础组件、10 个核心业务模块与外部平台适配器
 */
@SpringBootApplication(scanBasePackages = "com.videoreach")
public class Application {

    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
