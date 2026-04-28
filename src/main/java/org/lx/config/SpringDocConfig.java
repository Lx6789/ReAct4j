package org.lx.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

/**
 * @Title: SpringDocConfig
 * @Author: MrLu2
 * @Package: org.lx.config
 * @Date: 2026/4/28 14:45
 * @Description: 接口文档
 */

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "ReAct4j API",
                version = "1.0",
                description = "基于LangChain4j的多工具智能代理系统"
        )
)
public class SpringDocConfig {
}
