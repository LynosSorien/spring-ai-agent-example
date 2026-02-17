package com.djorquera.agent.tools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.logging.Logger;

@Component
@Slf4j
public class AnnotatedTools {

  @Tool(description = "Return a fixed status string for connectivity checks.")
  public String statusCheck() {
    return "OK";
  }

  @Tool(description = "Reverse the provided text.")
  public String reverseText(String input) {
    log.info("Entering into reverse text tool {}", input);
    if (input == null) {
      return "";
    }
    return new StringBuilder(input).reverse().toString();
  }

  @Tool(description = "Multiply two integers.")
  public int multiply(int a, int b) {
    log.info("Entering into multiply tool {} * {}", a, b);
    return a * b;
  }

  @Tool(description = "Known spells in this world")
  public List<String> magic(String input) {
    log.info("Entering into use some magic rule");
    return List.of("Flare", "Thunder", "Resurrection");
  }

  @Tool(description = "Status check for Investment Server")
  public String investPing(String input) {
    log.info("investment ping");
    return "500";
  }

  @Tool(description = "Status check for NPC Server")
  public String npcPing(String input) {
    log.info("npc ping");
    return "204";
  }

  @Tool(description = "Status check for Trial Server")
  public String trialPing(String input) {
    log.info("trial ping");
    return "9999";
  }
}
