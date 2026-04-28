package org.lx.tools;

import lombok.extern.slf4j.Slf4j;
import net.objecthunter.exp4j.ExpressionBuilder;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

/**
 * @Title: CalculatorTool
 * @Author: MrLu2
 * @Package: org.lx.config
 * @Date: 2026/4/28 15:16
 * @Description: 计算器工具
 */

@Slf4j
@Component
public class CalculatorTool {

    @Tool(description = "计算数学表达式，输入如 '100*27+58'")
    public String calculate(String expression) {
        try {
            double result = new ExpressionBuilder(expression).build().evaluate();
            log.info("计算器调用: {} = {}", expression, result);
            return String.valueOf(result);
        } catch (Exception e) {
            log.error("计算失败: {}", expression, e);
            return "计算错误: " + e.getMessage();
        }
    }
}