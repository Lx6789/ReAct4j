package org.lx.tools;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @Title: WebSearchTool
 * @Author: MrLu2
 * @Package: org.lx.tools
 * @Date: 2026/4/28 15:17
 * @Description: 百度搜索工具
 */

@Slf4j
@Component
public class WebSearchTool {

    @Value("${baidu.appbuilder.api-key}")
    private String apiKey;

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client = HttpClient.newHttpClient();

    /**
     * 调用百度千帆搜索
     * @param query 搜索关键词
     */
    @Tool(description = "调用百度千帆搜索")
    public String search(String query) {
        try {
            // 1. 使用官方文档中的接口地址[citation:7]
            String url = "https://qianfan.baidubce.com/v2/ai_search/chat/completions";

            // 2. 构建符合接口要求的请求体[citation:7]
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("messages", List.of(Map.of("role", "user", "content", query)));
            requestBody.put("model", "ernie-3.5-8k"); // 或者使用其他可用模型

            String body = mapper.writeValueAsString(requestBody);

            // 3. 使用正确的鉴权Header: X-Appbuilder-Authorization[citation:7]
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("X-Appbuilder-Authorization", "Bearer " + apiKey)
                .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            log.info("百度API响应状态码: {}", response.statusCode());
            log.info("百度API响应体: {}", response.body());

            if (response.statusCode() == 200) {
                JsonNode root = mapper.readTree(response.body());
                // 4. 按新的响应格式提取内容[citation:7]
                String content = root.path("choices").get(0).path("message").path("content").asText();
                log.info("搜索完成: {}", query);
                return content;
            } else {
                log.error("搜索接口返回非200状态码: {}", response.statusCode());
                return "搜索服务暂时不可用，请稍后重试";
            }
        } catch (Exception e) {
            log.error("搜索失败: {}", query, e);
            return "搜索出错: " + e.getMessage();
        }
    }
}
