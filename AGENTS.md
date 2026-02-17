# Spring Agent Project Notes

## Overview
This repository contains a minimal Spring Boot + Spring AI agent starter that talks to a local Ollama server.

## Requirements
- Java 17+
- Maven 3.9+
- Ollama running locally on http://localhost:11434
- Model available locally

## Run
- mvn spring-boot:run

## Configuration
- Ollama base URL and model are set in src/main/resources/application.yml

## Layout
- src/main/java/com/djorquera/agent/SpringAgentApplication.java
- src/main/java/com/djorquera/agent/agent/SimpleAgent.java
- src/main/java/com/djorquera/agent/agent/AnnotatedTools.java

## Notes
- The agent currently uses a dummy system rule and logs the response on startup.
- Swap the model tag in application.yml if your local Ollama model differs.
