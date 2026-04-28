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
 * @Title: BaikeTool
 * @Author: MrLu2
 * @Package: org.lx.tools
 * @Date: 2026/4/28 15:17
 * @Description: 百度百科工具
 */

@Slf4j
@Component
public class BaikeTool {

    @Value("${baidu.appbuilder.api-key}")
    private String apiKey;

    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client = HttpClient.newHttpClient();

    @Tool(description = "查询百度百科词条详情，输入词条名称")
    public String baike(String query) {
        try {
            String url = "https://qianfan.baidubce.com/v2/ai_search/chat/completions";

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("messages", List.of(Map.of("role", "user", "content", query)));
            requestBody.put("model", "ernie-3.5-8k");
            // 限制搜索资源类型为网页
            requestBody.put("resource_type_filter", List.of(Map.of("type", "web", "top_k", 5)));

            String body = mapper.writeValueAsString(requestBody);

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("X-Appbuilder-Authorization", "Bearer " + apiKey)
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(body, StandardCharsets.UTF_8))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            log.info("百科API响应状态码: {}", response.statusCode());

            if (response.statusCode() == 200) {
                JsonNode root = mapper.readTree(response.body());
                String content = root.path("choices").get(0).path("message").path("content").asText();
                log.info("百科查询完成: {}", query);
                return content;
            } else {
                log.error("百科接口返回非200状态码: {}", response.statusCode());
                return "百科服务暂时不可用，请稍后重试";
            }
        } catch (Exception e) {
            log.error("百科查询失败: {}", query, e);
            return "百科查询出错: " + e.getMessage();
        }
    }
}