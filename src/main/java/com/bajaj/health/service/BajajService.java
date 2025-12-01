package com.bajaj.health.service;

import com.bajaj.health.model.SolutionRequest;
import com.bajaj.health.model.WebhookResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class BajajService {

    @Autowired
    private RestTemplate restTemplate;

    private static final String GENERATE_WEBHOOK_URL = "https://bfhldevapigw.healthrx.co.in/hiring/generateWebhook/JAVA";

    public WebhookResponse generateWebhook() {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> body = new HashMap<>();
        body.put("name", "John Doe"); // Replace with actual name if needed, using generic as per prompt
        body.put("regNo", "REG12347"); // Even regNo as per prompt
        body.put("email", "john@example.com");

        HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(GENERATE_WEBHOOK_URL, request, String.class);
        System.out.println("Raw Response: " + response.getBody());
        
        try {
            com.fasterxml.jackson.databind.ObjectMapper mapper = new com.fasterxml.jackson.databind.ObjectMapper();
            return mapper.readValue(response.getBody(), WebhookResponse.class);
        } catch (Exception e) {
            throw new RuntimeException("Failed to parse response", e);
        }
    }

    public void submitSolution(String webhookUrl, String accessToken, String query) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.set("Authorization", accessToken); // Token as is, or "Bearer " + token? Prompt says "Authorization: <accessToken>"

        SolutionRequest solutionRequest = new SolutionRequest(query);
        HttpEntity<SolutionRequest> request = new HttpEntity<>(solutionRequest, headers);

        ResponseEntity<String> response = restTemplate.postForEntity(webhookUrl, request, String.class);
        System.out.println("Submission Response: " + response.getBody());
    }
}
