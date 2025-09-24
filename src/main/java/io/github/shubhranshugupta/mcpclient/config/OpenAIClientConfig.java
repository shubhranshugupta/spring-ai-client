package io.github.shubhranshugupta.mcpclient.config;

import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GENERIC_SYSTEM_PROMPT;
import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GEOMETRY_ALIGNMENT_SYSTEM_PROMPT;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.context.annotation.Bean;

//@Configuration
public class OpenAIClientConfig {

  @Bean
  public ChatClient genericChatClient(OpenAiChatModel openAiChatModel, ToolCallbackProvider tools) {
    return ChatClient.builder(openAiChatModel).defaultSystem(GENERIC_SYSTEM_PROMPT)
        .defaultToolCallbacks(tools).build();
  }

  @Bean
  public ChatClient alignmentChatClient(OpenAiChatModel openAiChatModel, ToolCallbackProvider tools) {
    return ChatClient.builder(openAiChatModel).defaultSystem(GEOMETRY_ALIGNMENT_SYSTEM_PROMPT)
        .defaultToolCallbacks(tools).build();
  }
}
