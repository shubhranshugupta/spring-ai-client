package io.github.shubhranshugupta.mcpclient.customizations;

import io.modelcontextprotocol.client.McpClient;
import java.time.Duration;
import org.springframework.ai.mcp.customizer.McpAsyncClientCustomizer;
import org.springframework.stereotype.Component;

@Component
public class CustomMcpAsyncClientCustomizer implements McpAsyncClientCustomizer {
  @Override
  public void customize(String serverConfigurationName, McpClient.AsyncSpec spec) {
    // Customize the async client configuration
    spec.requestTimeout(Duration.ofSeconds(30));
  }
}