package org.lx.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.lx.service.impl.ReActAgentServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "智能助理")
public class AgentController {

    private final ReActAgentServiceImpl agentService;

    @PostMapping("/chat")
    @Operation(summary = "与Agent对话")
    public String chat(@RequestBody String question) {
        return agentService.chat(question);
    }
}