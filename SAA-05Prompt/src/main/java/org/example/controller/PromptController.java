package org.example.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.ToolResponseMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class PromptController {
    @Resource(name = "deepseek")
    private ChatModel deepseekChatModel;

    @Resource(name = "qwen")
    private ChatModel qwenChatModel;

    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;

    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @GetMapping("/prompt/chat")
    public Flux<String> chat(@RequestParam(name="question") String question) {
        return deepseekChatClient.prompt()
                .system("你是一个法律助手，只回答法律问题，其他问题回复，我只能回答法律相关问题，其他无可奉告")
                .user(question)
                .stream()
                .content();
    }

    @GetMapping("/prompt/chat2")
    public Flux<ChatResponse> chat2(@RequestParam(name="question") String question) {
        SystemMessage sm = new SystemMessage("你是一个讲故事的助手，每个故事控制在300字以内");
        UserMessage um = new UserMessage(question);
        Prompt prompt = new Prompt(sm, um);
        return deepseekChatModel.stream(prompt);
    }

    @GetMapping("/prompt/chat3")
    public Flux<String> chat3(@RequestParam(name="question") String question) {
        SystemMessage sm = new SystemMessage("你是一个讲故事的助手，每个故事控制在300字以内且以HTML格式返回");
        UserMessage um = new UserMessage(question);
        Prompt prompt = new Prompt(sm, um);
        return deepseekChatModel.stream(prompt).map(resp -> resp.getResults().get(0).getOutput().getText());
    }

    @GetMapping("/prompt/chat4")
    public String chat4(@RequestParam(name="question") String question) {
        AssistantMessage am =  qwenChatClient.prompt()
                .user(question)
                .call()
                .chatResponse()
                .getResult()
                .getOutput();
        return am.getText();
    }

    @GetMapping("/prompt/chat5")
    public String chat5(@RequestParam(name="city") String city) {
        String answer = deepseekChatClient.prompt()
                .user(city+"未来3天天气情况如何？")
                .call()
                .chatResponse()
                .getResult()
                .getOutput()
                .getText();

        ToolResponseMessage toolResponseMessage =  ToolResponseMessage.builder()
                .responses(List.of(new ToolResponseMessage.ToolResponse("1", "获得天气", city)))
                .build();
        String toolResponse = toolResponseMessage.getText();

        String result = answer + toolResponse;

        return result;
    }
}
