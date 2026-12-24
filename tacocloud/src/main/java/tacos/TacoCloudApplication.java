package tacos;

import java.util.Collections;
import java.util.Map;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.webmvc.autoconfigure.error.ErrorViewResolver;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Bean;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.web.servlet.ModelAndView;

@SpringBootApplication
public class TacoCloudApplication {

  private final Environment environment;

  public TacoCloudApplication(Environment environment) {
    this.environment = environment;
  }

  public static void main(String[] args) {
    SpringApplication.run(TacoCloudApplication.class, args);
  }

  @EventListener(ApplicationReadyEvent.class)
  public void postTacoOnStartup() {
    String port = environment.getProperty(
        "local.server.port",
        environment.getProperty("server.port", "8080"));
    String json = "{\"name\":\"Curl Taco\",\"ingredients\":["
        + "{\"id\":\"FLTO\",\"name\":\"Flour Tortilla\",\"type\":\"WRAP\"},"
        + "{\"id\":\"CHED\",\"name\":\"Cheddar\",\"type\":\"CHEESE\"}]}";
    HttpRequest request = HttpRequest.newBuilder()
        .uri(URI.create("http://localhost:" + port + "/api/tacos"))
        .header("Content-Type", "application/json")
        .header("Accept", "application/json")
        .POST(HttpRequest.BodyPublishers.ofString(json))
        .build();

    try {
      HttpResponse<String> response = HttpClient.newHttpClient()
          .send(request, HttpResponse.BodyHandlers.ofString());
      if (response.statusCode() != HttpStatus.CREATED.value()) {
        throw new IllegalStateException(
            "Startup Taco POST failed with HTTP " + response.statusCode()
                + ": " + response.body());
      }
    } catch (InterruptedException e) {
      Thread.currentThread().interrupt();
      throw new IllegalStateException("Startup Taco POST was interrupted", e);
    } catch (IOException e) {
      throw new IllegalStateException("Unable to send startup Taco POST", e);
    }
  }
  
  // To avoid 404s when using Angular HTML 5 routing
  @Bean
  ErrorViewResolver supportPathBasedLocationStrategyWithoutHashes() {
      return new ErrorViewResolver() {
          @Override
          public ModelAndView resolveErrorView(HttpServletRequest request, HttpStatus status, Map<String, Object> model) {
              return status == HttpStatus.NOT_FOUND
                      ? new ModelAndView("index.html", Collections.<String, Object>emptyMap(), HttpStatus.OK)
                      : null;
          }
      };
  }
  
}
