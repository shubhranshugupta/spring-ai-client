package io.github.shubhranshugupta.mcpclient.rest;

import io.github.shubhranshugupta.mcpclient.model.GeometryAlignmentInput;
import io.github.shubhranshugupta.mcpclient.model.GeometryAlignmentOutput;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
public class GeometryAlignmentController {

    @Qualifier("alignmentChatClient")
    @Autowired
    private ChatClient chatClient;

    @PostMapping("/align-geometry")
    public GeometryAlignmentOutput alignGeometry(@RequestBody GeometryAlignmentInput input) {
        try {
            Prompt prompt = new PromptTemplate("Align geometry " + input.sourceWkt() + " to " + input.targetWkt()).create();
            log.info("Generated Prompt: {}", prompt);
            return this.chatClient.prompt(prompt)
                .advisors(new SimpleLoggerAdvisor())
                .call()
                .entity(GeometryAlignmentOutput.class);
        } catch (Exception e) {
            log.error("Error during geometry alignment", e);
            throw e;
        }
    }
}
