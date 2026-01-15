package org.example.conntroller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class ChatClientController {
//    private final ChatClient chatClient;

    // 无法直接注入，依赖ChatModel，需要手动创建
//    public ChatClientController(ChatModel chatModel) {
//        this.chatClient = ChatClient.builder(chatModel).build();
//    }
    @Resource
    private ChatClient chatClient;

    @GetMapping("/chatclient/dochat")
    public Flux<String> doChat(@RequestParam(name = "msg", defaultValue = "2加9等于几") String msg) {
        return chatClient.prompt().user(msg).stream().content();
    }
}
