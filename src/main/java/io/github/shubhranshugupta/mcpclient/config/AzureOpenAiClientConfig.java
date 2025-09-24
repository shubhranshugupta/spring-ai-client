package io.github.shubhranshugupta.mcpclient.config;

import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GENERIC_SYSTEM_PROMPT;
import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GEOMETRY_ALIGNMENT_SYSTEM_PROMPT;
import static io.github.shubhranshugupta.mcpclient.constants.Prompts.GEOMETRY_ALIGNMENT_SYSTEM_PROMPT_SIMPLE;

import org.springframework.ai.azure.openai.AzureOpenAiChatModel;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AzureOpenAiClientConfig {
  @Autowired
  ChatMemory chatMemory;

  @Bean
  public ChatClient genericChatClient(AzureOpenAiChatModel azureOpenAiChatModel, ToolCallbackProvider tools) {
    return ChatClient.builder(azureOpenAiChatModel)
        .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
        .defaultSystem(GENERIC_SYSTEM_PROMPT)
        .defaultToolCallbacks(tools).build();
  }

  @Bean
  public ChatClient alignmentChatClient(AzureOpenAiChatModel azureOpenAiChatModel, ToolCallbackProvider tools) {
    return ChatClient.builder(azureOpenAiChatModel)
        .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
        .defaultSystem(GEOMETRY_ALIGNMENT_SYSTEM_PROMPT_SIMPLE)
        .defaultToolCallbacks(tools).build();
  }
}
