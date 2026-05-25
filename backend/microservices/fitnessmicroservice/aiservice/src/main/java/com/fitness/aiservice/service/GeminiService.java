package com.fitness.aiservice.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.util.retry.Retry;

import java.time.Duration;
import java.util.Map;

@Service
@Slf4j
public class GeminiService {

    private final WebClient webClient;

    @Value("${gemini.api.url}")
    private String geminiApiUrl;

    @Value("${gemini.api.key}")
    private String geminiApiKey;

    @Autowired
    public GeminiService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    // Renamed from 'recommendations' to 'getAnswer' to match your ActivityAIService
    public String getAnswer(String prompt) {

        Map<String,Object> requestBody = Map.of("contents", new Object[]{
                Map.of("parts", new Object[]{
                        Map.of("text", prompt), // passing the prompt here
                }),
        });

        try {
            return webClient.post()
                    .uri(geminiApiUrl)
                    .header("Content-Type", "application/json")
                    .header("x-goog-api-key", geminiApiKey)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(String.class)
                    // Automatically retry up to 3 times, waiting 2 seconds between attempts
                    .retryWhen(Retry.backoff(3, Duration.ofSeconds(2))
                            .filter(throwable -> throwable instanceof WebClientResponseException.ServiceUnavailable ||
                                    throwable instanceof WebClientResponseException.TooManyRequests))
                    .block();

        } catch (WebClientResponseException e) {
            log.error("Gemini API Error! Status: {}, Response: {}", e.getStatusCode(), e.getResponseBodyAsString());
            // Return a JSON-formatted error string so your ActivityAIService doesn't crash when parsing
            return "{\"error\": \"Failed to generate AI recommendations due to API error.\"}";
        } catch (Exception e) {
            log.error("An unexpected error occurred while calling Gemini", e);
            return "{\"error\": \"An unexpected error occurred.\"}";
        }
    }
}