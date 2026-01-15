package org.example.controller;

import jakarta.annotation.Resource;
import org.example.entity.Student;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StructuredOutputController {
    @Resource(name = "qwenChatClient")
    private ChatClient chatClient;

    @GetMapping("/structuredoutput/chat")
    public Student chat(@RequestParam(name = "name") String name,
                        @RequestParam(name = "email") String email) {
        return chatClient.prompt()
                .user(promptUserSpec -> promptUserSpec.text("学号1001， 我叫{name},大学专业计算机科学与技术，邮箱{email}")
                        .param("name", name)
                        .param("email", email)).call().entity(Student.class);
    }

    @GetMapping("/structuredoutput/chat2")
    public Student chat2(@RequestParam(name = "name") String name,
                         @RequestParam(name = "email") String email) {
        String stringTemplate = """
                学号1002， 我叫{name},大学专业软件工程，邮箱{email}
                """;
        return chatClient.prompt()
                .user(promptUserSpec -> promptUserSpec.text(stringTemplate)
                        .param("name", name)
                        .param("email", email)).call().entity(Student.class);
    }

}
