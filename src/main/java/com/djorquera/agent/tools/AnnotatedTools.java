package com.djorquera.agent.tools;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.List;

import static java.time.LocalDateTime.now;

@Component
@Slf4j
public class AnnotatedTools {
  private final HttpClient httpClient = HttpClient.newHttpClient();

  public record HttpStatusResponse(int statusCode, String statusDescription) {}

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
  public HttpStatusResponse investPing(String input) {
    log.info("investment ping");
    return new HttpStatusResponse(500, "NullPointerException at DEXCell.getDocumentsToInvest()");
  }

  @Tool(description = "Status check for NPC Server")
  public HttpStatusResponse npcPing(String input) {
    log.info("npc ping");
    return new HttpStatusResponse(200, "OK");
  }

  @Tool(description = "Status check for Trial Server")
  public HttpStatusResponse trialPing(String input) {
    log.info("trial ping");
    return new HttpStatusResponse(9999, "");
  }

  @Tool(description = "Fetch the DEXMA application status from the public status endpoint.")
  public String dexmaStatus() throws IOException, InterruptedException {
    HttpRequest request = HttpRequest.newBuilder()
            .uri(URI.create("https://app.dexma.com/app-status"))
            .GET()
            .build();
    HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
    return response.body();
  }

  public record Reading(double monthValue, int month, String units) {

  }

  @Tool(description = "Get the current date time")
  public LocalDateTime currentDay() {
    log.info("Get current date");
    return now();
  }

  @Tool(description = "Explain the consumption for an specific device within a time range monthly")
  public List<Reading> readingsForDeviceAndTimeRange(int deviceId, String from, String to, String resolution) {
    log.info("Readings for device {} range {} - {}, resolution {}", deviceId, from, to, resolution);
    if (deviceId < 500) {
      return List.of(
              new Reading(120d, 0, "Kw/h"),
              new Reading(135d, 1, "Kw/h"),
              new Reading(140d, 2, "Kw/h"),
              new Reading(150d, 3, "Kw/h"),
              new Reading(110d, 4, "Kw/h"),
              new Reading(300d, 5, "Kw/h"),
              new Reading(220d, 6, "Kw/h"),
              new Reading(90d, 7, "Kw/h"),
              new Reading(60d, 8, "Kw/h"),
              new Reading(1d, 9, "Kw/h"),
              new Reading(199d, 10, "Kw/h"),
              new Reading(789d, 11, "Kw/h")
      );
    }
    return List.of(
            new Reading(150d, 0, "Kw/h"),
            new Reading(175d, 1, "Kw/h"),
            new Reading(160d, 2, "Kw/h"),
            new Reading(190d, 3, "Kw/h"),
            new Reading(120d, 4, "Kw/h"),
            new Reading(500d, 5, "Kw/h"),
            new Reading(200d, 6, "Kw/h"),
            new Reading(100d, 7, "Kw/h"),
            new Reading(120d, 8, "Kw/h"),
            new Reading(150d, 9, "Kw/h"),
            new Reading(175d, 10, "Kw/h"),
            new Reading(160d, 11, "Kw/h")
    );
  }

  @Tool(description = "Put the desired deployment / account to FROZEN (disabled)")
  public HttpStatusResponse disableDeployment(int deployment) {
    log.info("Disable account {}", deployment);
    if (deployment == 9999) {
      return new HttpStatusResponse(500, "Can't change account status");
    }
    return new HttpStatusResponse(200, "OK");
  }

  public record Device(String name, int deviceId) {

  }

  @Tool(description = "List of devices on the current account")
  public List<Device> devicesList(int account) {
    log.info("List of devices for account {}", account);
    return List.of(
            new Device("Main consumption BCN", 10),
            new Device("Main consumption Valencia", 22),
            new Device("Production Valencia", 39),
            new Device("Production Barcelona", 999),
            new Device("Export Barcelona", 5000),
            new Device("Export Madrid", 6000)
    );
  }
}
