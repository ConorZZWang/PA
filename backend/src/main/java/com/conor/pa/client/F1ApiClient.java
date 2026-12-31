package com.conor.pa.client;

import com.conor.pa.dto.F1SessionDto;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class F1ApiClient {

    private final RestClient restClient;

    public F1ApiClient(RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("https://api.openf1.org/v1")
                .build();
    }

    public F1SessionDto[] getSessions(int year) {

        return restClient.get()
                .uri("/sessions?year={year}", year)
                .retrieve()
                .body(F1SessionDto[].class);
    }
}