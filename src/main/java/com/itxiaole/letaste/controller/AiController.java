package com.itxiaole.letaste.controller;

//import com.itxiaole.letaste.service.Assistant;
//import dev.langchain4j.service.UserMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

@RestController
@RequestMapping("/api/ai")
@Slf4j
public class AiController {

//    @Autowired
//    private Assistant assistant;

//    @GetMapping("/chat")
//    public String chat(String prompt) {
//        return assistant.chat(prompt);
//    }


    @Autowired
    private ChatClient chatClient;

    @Autowired
    private ChatClient serviceClient;

    @GetMapping(value = "/chat", produces = "text/html;charset=utf-8")
    public Flux<String> chat(String prompt, String chatId) {
        log.info("用户输入：{}，调用AI", prompt);
        return serviceClient.prompt()
                .user(prompt)
                .advisors(a -> a.param(CONVERSATION_ID, chatId))
                .stream()
                .content();

    }

//    @GetMapping(value = "/chat", produces = "text/html;charset=utf-8")
//    public Flux<String> chat(String prompt, String chatId) {
//        log.info("用户输入：{}，调用AI", prompt);
//        return chatClient.prompt()
//                .user(prompt)
//                .advisors(a -> a.param(CONVERSATION_ID, chatId))
//                .stream()
//                .content();
//
//    }
}