package com.bajaj.health.model;

import lombok.Data;

@Data
@com.fasterxml.jackson.annotation.JsonIgnoreProperties(ignoreUnknown = true)
public class WebhookResponse {
    @com.fasterxml.jackson.annotation.JsonProperty("webhook")
    private String webhookUrl;
    
    @com.fasterxml.jackson.annotation.JsonProperty("accessToken")
    private String accessToken;
}
