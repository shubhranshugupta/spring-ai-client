package io.github.shubhranshugupta.mcpclient.rest;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class ChatController {

    @Qualifier("genericChatClient")
    @Autowired
    private ChatClient chatClient;

    @PostMapping("/chat")
    public String handleChat(@RequestBody String userInput) {
        try {
            Prompt prompt = new PromptTemplate(userInput).create();
            log.info("Generated Prompt: {}", prompt);

            return this.chatClient.prompt(prompt)
                .call()
                .content();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }
}
