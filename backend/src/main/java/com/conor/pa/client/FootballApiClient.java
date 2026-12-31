package com.conor.pa.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import com.conor.pa.dto.FootballDataResponse;

@Component 
public class FootballApiClient {
    private final RestClient restClient;

    public FootballApiClient(
        RestClient.Builder builder,
        @Value("${football.api.token}") String apiToken){
            this.restClient = builder
                .baseUrl("https://api.football-data.org/v4")
                .defaultHeader("X-Auth-Token", apiToken)
                .build();
    }

    public FootballDataResponse getMatches(long teamId){
        return restClient.get()
            .uri("/teams/{id}/matches",teamId)
            .retrieve()
            .body(FootballDataResponse.class);
    }
}