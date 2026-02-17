# Spring Agent (Spring AI + Ollama)

Minimal Spring Boot 4 + Spring AI agent that talks to a local Ollama server and exposes a few dummy tools. It runs as a CLI app so you can chat with the agent from the terminal.

## Prerequisites
- Java 21+
- Maven 3.9+
- Ollama running on `http://localhost:11434`
- A tool-capable model pulled locally (examples: `llama3.1:8b`, `qwen2.5:7b`)

## Run
```bash
mvn spring-boot:run
```

You will see a prompt:
```
> 
```
Type messages and press Enter. Type `exit` to quit.

## Configuration
`src/main/resources/application.yml`
- `spring.ai.ollama.base-url`: Ollama host
- `spring.ai.ollama.chat.options.model`: model name/tag

Example:
```yaml
spring:
  ai:
    ollama:
      base-url: http://localhost:11434
      chat:
        options:
          model: llama3.1:8b
```

## Tools
This project shows two ways to expose tools:

1) **`@Tool` annotated methods** (registered via `toolCallbacks`), for example:
- `statusCheck()`
- `reverseText(String input)`
- `multiply(int a, int b)`

The agent currently uses the `@Tool` methods. If you want to switch to the functional tools or enable both, update `SimpleAgent`.

## Layout
- `src/main/java/com/djorquera/agent/SpringAgentApplication.java`: Boot app + interactive loop
- `src/main/java/com/djorquera/agent/agent/SimpleAgent.java`: ChatClient wrapper
- `src/main/java/com/djorquera/agent/tools/AnnotatedTools.java`: `@Tool` tools

## Notes
- If you see a macOS Netty DNS warning, it is safe to ignore. Add `io.netty:netty-resolver-dns-native-macos` if you want to silence it.
