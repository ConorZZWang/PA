package com.conor.pa.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.Instant;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FootballDataResponse(
    List<ApiMatch> matches 
) {
    @JsonIgnoreProperties(ignoreUnknown = true)
    public record ApiMatch(
        Long id,
        Instant utcDate,
        Team homeTeam,
        Team awayTeam,
        Competition competition,
        String status
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Team(
        String name
    ) {}

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record Competition(
        String name
    ) {}
}
