package org.lx.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.lx.tools.BaikeTool;
import org.lx.tools.CalculatorTool;
import org.lx.tools.WebSearchTool;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.tool.function.FunctionToolCallback;
import org.springframework.stereotype.Service;

/**
 * @Title: ReActAgentServiceImpl
 * @Author: MrLu2
 * @Package: org.lx.service.Impl
 * @Date: 2026/4/28 15:15
 * @Description: agent实现类
 */

@Slf4j
@Service
public class ReActAgentServiceImpl {

    private final ChatClient chatClient;

    public ReActAgentServiceImpl(ChatModel chatModel,
                                 CalculatorTool calculator,
                                 WebSearchTool search,
                                 BaikeTool baike) {

        this.chatClient = ChatClient.builder(chatModel)
                .defaultTools(calculator, search, baike)
                .build();
    }

    public String chat(String question) {
        log.info("用户提问: {}", question);
        return chatClient.prompt()
                .user(question)
                .call()
                .content();
    }
}
