package org.example.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class McpClientController {

    @Resource
    private ChatModel chatModel;

    @Resource
    private ChatClient chatClient;

    @GetMapping("/mcp/chat")
    public Flux<String> chat(@RequestParam(value = "msg", defaultValue = "北京") String msg) {
        return chatClient.prompt(msg).stream().content();
    }

    @GetMapping("/mcp/chat2")
    public Flux<String> chat2(@RequestParam(value = "msg", defaultValue = "北京") String msg) {
        return chatModel.stream(msg);
    }
}
