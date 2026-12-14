
package com.example.ehc_appeal.client;

import com.example.ehc_appeal.model.TokenResponse;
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

    public EicAuthClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String getAccessToken() {

        System.out.println("[EHC] Requesting JWT from EIC...");

        String url =
                "http://localhost:1000/api/auth/token";
        //        "http://server/api/auth/token";
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, String> credentials = Map.of(
                "clientId", "ehc-system",
                "clientSecret", "ehc-secret-123"
        );

        HttpEntity<Map<String, String>> request =
                new HttpEntity<>(credentials, headers);

        TokenResponse response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                request,
                TokenResponse.class
        ).getBody();

        if (response == null || response.getAccessToken() == null) {
            throw new IllegalStateException("EIC did not return an access token");
        }

        System.out.println("[EHC] JWT received from EIC!");

        return response.getAccessToken();
    }
}
