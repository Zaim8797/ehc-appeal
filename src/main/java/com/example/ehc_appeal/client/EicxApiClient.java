package com.example.ehc_appeal.client;

import com.example.ehc_appeal.model.AwardCaseResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@Component
public class EicxApiClient {

    @Autowired
    private RestTemplate restTemplate;

    private final String EICX_API =
            "http://localhost:1000/api/award-number";
//            "http://server/api/award-number"

    public AwardCaseResponse getAward(String awardNumber) {

        URI uri = UriComponentsBuilder
                .fromUriString(EICX_API)
                .queryParam("awardNumber", awardNumber)
                .build()
                .encode()
                .toUri();

        return restTemplate.getForObject(
                uri,
                AwardCaseResponse.class
        );
    }
}