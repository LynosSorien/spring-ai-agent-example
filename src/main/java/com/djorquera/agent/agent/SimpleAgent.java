package com.djorquera.agent.agent;

import org.springframework.ai.chat.client.ChatClient;
import com.djorquera.agent.tools.AnnotatedTools;
import org.springframework.ai.support.ToolCallbacks;
import org.springframework.ai.tool.ToolCallback;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class SimpleAgent {

  private final ChatClient chatClient;
  private final List<ToolCallback> toolCallbacks;
  private final DummyRule rule = new DummyRule(
      "You are a Spring AI agent. Reply briefly and confirm readiness to connect an MCP server.");

  public SimpleAgent(ChatClient.Builder builder, AnnotatedTools annotatedTools) {
    this.chatClient = builder.build();
    this.toolCallbacks = Arrays.stream(ToolCallbacks.from(annotatedTools)).toList();
  }

  public String run(String input) {
    return chatClient.prompt()
        .system(rule.description())
        .user(input)
        //.tools("timeTool", "echoTool", "sumTool")
        .toolCallbacks(toolCallbacks)
        .call()
        .content();
  }
}
