package org.example.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.messages.Message;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
public class RedisMemoryController {
    @Resource(name = "qwenChatClient")
    private ChatClient chatClient;

    @Resource
    private MessageWindowChatMemory chatMemory;

    @GetMapping("/redismemory/chat")
    public String chat(@RequestParam(value = "query", defaultValue = "你好，我的外号是影子，请记住呀") String query,
                       @RequestParam(value = "conversation_id", defaultValue = "yingzi") String conversationId) {
        return chatClient.prompt(query)
                .advisors(e -> e.param(CONVERSATION_ID, conversationId))
                .call()
                .content();
    }

    @GetMapping("/redismemory/message")
    public List<Message> message(@RequestParam(value = "conversation_id", defaultValue = "yingzi") String conversationId) {
        return chatMemory.get(conversationId);
    }
}
