package org.example.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.Map;

@RestController
public class PromptTemplateController {
    @Resource(name = "deepseek")
    private ChatModel deepseekChatModel;

    @Resource(name = "qwen")
    private ChatModel qwenChatModel;

    @Resource(name = "deepseekChatClient")
    private ChatClient deepseekChatClient;

    @Resource(name = "qwenChatClient")
    private ChatClient qwenChatClient;

    @Value("classpath:/prompttemplate/atguigu-template.txt")
    private org.springframework.core.io.Resource userTemplate;

    @GetMapping("/prompttemplate/chat")
    public Flux<String> chat(@RequestParam(name="topic") String topic,
                             @RequestParam(name="outputFormat") String outputFormat,
                             @RequestParam(name="wordCount") String wordCount) {
        PromptTemplate promptTemplate = new PromptTemplate("" +
                "讲一个关于{topic}的故事" +
                "并以{outputFormat}格式输出，" +
                "字数控制在{wordCount}字以内");

        Prompt prompt = promptTemplate.create(Map.of(
                "topic", topic,
                "outputFormat", outputFormat,
                "wordCount", wordCount));

        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat2")
    public Flux<String> chat2(@RequestParam(name="topic") String topic,
                              @RequestParam(name="outputFormat") String outputFormat,
                              @RequestParam(name="wordCount") String wordCount) {
        PromptTemplate promptTemplate = new PromptTemplate(userTemplate);

        Prompt prompt = promptTemplate.create(Map.of(
                "topic", topic,
                "outputFormat", outputFormat,
                "wordCount", wordCount));

        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat3")
    public Flux<String> chat3(@RequestParam(name="systemTopic") String systemTopic,
                              @RequestParam(name="userTopic") String userTopic) {
        SystemPromptTemplate systemPromptTemplate = new SystemPromptTemplate("你是{systemTopic}助手，只回答{systemTopic}的问题");
        Message sysMessage = systemPromptTemplate.createMessage(Map.of("systemTopic", systemTopic));

        PromptTemplate userPromptTemplate = new PromptTemplate("解释一下{userTopic}");
        Message userMessage = userPromptTemplate.createMessage(Map.of("userTopic", userTopic));

        Prompt prompt = new Prompt(sysMessage, userMessage);
        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat4")
    public Flux<String> chat4(@RequestParam(name="question") String question) {
        SystemMessage systemMessage = new SystemMessage("你是一个java编程助手，拒绝回答非技术问题");
        UserMessage userMessage = new UserMessage(question);
        Prompt prompt = new Prompt(systemMessage, userMessage);
        return deepseekChatClient.prompt(prompt).stream().content();
    }

    @GetMapping("/prompttemplate/chat5")
    public Flux<String> chat5(@RequestParam(name="question") String question) {
        return deepseekChatClient.prompt()
                .system("你是一个java编程助手，拒绝回答非技术问题")
                .user(question)
                .stream()
                .content();
    }
}
