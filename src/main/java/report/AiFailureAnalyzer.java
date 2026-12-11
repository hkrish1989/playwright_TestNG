package report;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.List;
import java.util.Map;

public class AiFailureAnalyzer {

    private static final String API_KEY = "ab9cc341-0492-49b0-9b76-e7904b1597e0";
    private static final String ENDPOINT =
            "https://googleapis.com" + API_KEY;

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(10))
            .build();
    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static String diagnose(String testName, String errorMessage, String currentUrl, String trimmedDom) {
        if (API_KEY == null || API_KEY.isBlank()) {
            return "AI Analysis skipped: GEMINI_API_KEY not set.";
        }

        try {
            String prompt = String.format(
                    "You are a senior QA Automation Engineer. A Playwright Java test failed.\n" +
                    "Test Name: %s\n" +
                    "Current URL: %s\n" +
                    "Error: %s\n" +
                    "Trimmed Page DOM:\n%s\n\n" +
                    "Provide a concise 3-bullet root-cause analysis:\n" +
                    "1. Likely Cause (Locator change, timing/sync issue, or app bug)\n" +
                    "2. Evidence from the DOM/Error\n" +
                    "3. Suggested Fix",
                    testName, currentUrl, errorMessage, trimmedDom
            );

            Map<String, Object> payload = Map.of(
                    "contents", List.of(
                            Map.of("parts", List.of(Map.of("text", prompt)))
                    )
            );

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(ENDPOINT))
                    .header("Content-Type", "application/json")
                    .timeout(Duration.ofSeconds(20))
                    .POST(HttpRequest.BodyPublishers.ofString(MAPPER.writeValueAsString(payload)))
                    .build();

            HttpResponse<String> response = CLIENT.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                JsonNode root = MAPPER.readTree(response.body());
                return root.path("candidates").get(0)
                           .path("content").path("parts").get(0)
                           .path("text").asText();
            } else {
            	System.out.println("AI Analysis failed with status: " + response.statusCode() + ", body: " + response.body());
                return "AI Analysis failed (HTTP " + response.statusCode() + ")";
            }
        } catch (Exception e) {
        	System.out.println("AI Analysis error: " + e.getMessage());
            return "AI Analysis error: " + e.getMessage();
        }
    }
}
