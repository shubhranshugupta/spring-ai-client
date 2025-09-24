package io.github.shubhranshugupta.mcpclient.config;

import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GENERIC_SYSTEM_PROMPT;
import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GEOMETRY_ALIGNMENT_SYSTEM_PROMPT;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;

//@Configuration
public class OllamaClientConfig {

  @Bean
  public ChatClient genericChatClient(OllamaChatModel ollamaModel, ToolCallbackProvider tools) {
    return ChatClient.builder(ollamaModel).defaultSystem(GENERIC_SYSTEM_PROMPT)
        .defaultToolCallbacks(tools).build();
  }

  @Bean
  public ChatClient alignmentChatClient(OllamaChatModel ollamaModel, ToolCallbackProvider tools) {
    return ChatClient.builder(ollamaModel).defaultSystem(GEOMETRY_ALIGNMENT_SYSTEM_PROMPT)
        .defaultToolCallbacks(tools).build();
  }
}
