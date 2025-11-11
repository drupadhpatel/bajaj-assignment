package com.example.bajaj.service;

import com.example.bajaj.dto.GenerateWebhookRequest;
import com.example.bajaj.dto.GenerateWebhookResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class WebhookService {
	private final RestTemplate restTemplate;

	@Value("${hiring.generate-url}")
	private String generateUrl;

	@Value("${hiring.name}")
	private String name;
	@Value("${hiring.reg-no}")
	private String regNo;
	@Value("${hiring.email}")
	private String email;

	public WebhookService(RestTemplate restTemplate) {
		this.restTemplate = restTemplate;
	}

	public GenerateWebhookResponse generateWebhook() {
		GenerateWebhookRequest payload = new GenerateWebhookRequest(name, regNo, email);
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		HttpEntity<GenerateWebhookRequest> request = new HttpEntity<>(payload, headers);
		ResponseEntity<GenerateWebhookResponse> response = restTemplate.postForEntity(
				generateUrl, request, GenerateWebhookResponse.class);
		return response.getBody();
	}

	public void postFinalQuery(String webhookUrl, String accessToken, String finalQuery) {
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);
		headers.set("Authorization", accessToken);
		Map<String, String> body = Map.of("finalQuery", finalQuery);
		HttpEntity<Map<String, String>> request = new HttpEntity<>(body, headers);
		restTemplate.postForEntity(webhookUrl, request, String.class);
	}
}


