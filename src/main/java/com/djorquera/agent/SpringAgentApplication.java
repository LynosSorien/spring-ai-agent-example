package com.djorquera.agent;

import com.djorquera.agent.agent.SimpleAgent;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Scanner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
@Slf4j
public class SpringAgentApplication {

  public static void main(String[] args) {
    SpringApplication.run(SpringAgentApplication.class, args);
  }

  @Bean
  CommandLineRunner runAgent(SimpleAgent agent) {
    return args -> {
      try (Scanner scanner = new Scanner(System.in)) {
        log.info("Interactive agent ready. Type 'exit' to quit.");
        while (true) {
          System.out.print("> ");
          if (!scanner.hasNextLine()) {
            break;
          }
          String input = scanner.nextLine();
          if ("exit".equalsIgnoreCase(input.trim())) {
            break;
          }
          String response = agent.run(input);
          log.info("Agent response: {}", response);
        }
      }
    };
  }
}
