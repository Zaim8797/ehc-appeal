
package com.example.ehc_appeal.client;

import com.example.ehc_appeal.model.AwardCaseResponse;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Component
public class EicApiClient {

    private final RestTemplate restTemplate;
    private final EicAuthClient eicAuthClient;

    public EicApiClient(
            RestTemplate restTemplate,
            EicAuthClient eicAuthClient) {
        this.restTemplate = restTemplate;
        this.eicAuthClient = eicAuthClient;
    }

    public AwardCaseResponse getAwardByNumber(String awardNumber) {

        String token = eicAuthClient.getAccessToken();

        String url = UriComponentsBuilder
                .fromUriString("http://localhost:1000/api/award-number")
                .queryParam("awardNumber", awardNumber)
                .toUriString();

        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

        HttpEntity<Void> request = new HttpEntity<>(headers);

        return restTemplate.exchange(
                url,
                HttpMethod.GET,
                request,
                AwardCaseResponse.class
        ).getBody();
    }
}
