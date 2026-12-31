package com.conor.pa.service;

import com.conor.pa.model.Match;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

import com.conor.pa.client.FootballApiClient;

@Service 
public class FootballService {

    private final FootballApiClient footballApiClient;

    public FootballService(FootballApiClient footballApiClient) {
        this.footballApiClient = footballApiClient;
    }

    public List<Match> getMatchs(){
        return List.of(
            new Match(
                1L,
                "Manchester City",
                "Liverpool",
                Instant.parse("2007-01-10T15:00:00Z"),
                "Premier League"
            ),
            new Match(
                2L,
                "Real Madrid",
                "Barcelona",
                Instant.parse("2007-01-10T20:00:00Z"),
                "La Liga"
            )
        );
    }

    public List<Match> getMathcesByTeam(String team){
        return getMatchs().stream().filter(match -> match.homeTeam().equalsIgnoreCase(team) || match.awayTeam().equalsIgnoreCase(team)).toList();
    }

    public String getRealMatches(long teamId) {
        return footballApiClient.getMatches(teamId);
    }

}
