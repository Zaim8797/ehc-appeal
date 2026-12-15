
package com.example.ehc_appeal.client;

import com.example.ehc_appeal.model.TokenResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class EicAuthClient {

    private final RestTemplate restTemplate;

    @Value("${eic.client-id}")
    private String clientId;

    @Value("${eic.client-secret}")
    private String clientSecret;

    @Value("${eic.auth-url}")
    private String authUrl;

    public EicAuthClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getAccessToken() {

        System.out.println("[EHC] Requesting JWT from EIC...");

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> credentials = Map.of(
                "clientId", clientId,
                "clientSecret", clientSecret
        );

        HttpEntity<Map<String, String>> request =
                new HttpEntity<>(credentials, headers);

        TokenResponse response = restTemplate.exchange(
                authUrl,
                HttpMethod.POST,
                request,
                TokenResponse.class
        ).getBody();

        if (response == null || response.getAccessToken() == null) {
            throw new IllegalStateException(
                    "EIC did not return an access token"
            );
        }

        System.out.println("[EHC] JWT received from EIC!");

        return response.getAccessToken();
    }
}
