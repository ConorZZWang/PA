package com.conor.pa.service;

import com.conor.pa.model.Match;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Comparator;
import java.util.Map;
import java.util.HashMap;

import com.conor.pa.client.FootballApiClient;
import com.conor.pa.dto.FootballDataResponse;
import com.conor.pa.entity.MatchEntity;
import com.conor.pa.repository.MatchRepository;

@Service 
public class FootballService {

    private final FootballApiClient footballApiClient;
    private final MatchRepository matchRepository;

    public FootballService(FootballApiClient footballApiClient, MatchRepository matchRepository) {
    
        this.footballApiClient = footballApiClient;
        this.matchRepository = matchRepository;
    
    }

    public List<Match> getMatchs(){
    
        return List.of(
            new Match(
                1L,
                "Manchester City",
                "Liverpool",
                Instant.parse("2007-01-10T15:00:00Z"),
                "Premier League",
                "FINISHED"
            ),
            new Match(
                2L,
                "Real Madrid",
                "Barcelona",
                Instant.parse("2007-01-10T20:00:00Z"),
                "La Liga",
                "FINISHED"
            )
        );
    }

    public List<Match> getMathcesByTeam(String team){
        
        return getMatchs().stream().filter(match -> match.homeTeam().equalsIgnoreCase(team) || match.awayTeam().equalsIgnoreCase(team)).toList();
    
    }

    public List<Match> getRealMatches(long teamId) {
        
        FootballDataResponse response = footballApiClient.getMatches(teamId);

        if (response == null || response.matches() == null){
            throw new IllegalStateException("Invalid API response");
        }

        return response.matches()
            .stream()
            .map(match -> new Match(
                match.id(),
                match.homeTeam().name(),
                match.awayTeam().name(),
                match.utcDate(),
                match.competition().name(),
                match.status()
            )).toList();
    }

    public List<Match> getUpcomingMatches(long teamId){
        
        Instant now = Instant.now();

        return getRealMatches(teamId)
            .stream()
            .filter(match -> match.kickOff() != null)
            .filter(match -> match.kickOff().isAfter(now))
            .filter(match -> 
                "SCHEDULED".equals(match.status())
                || "TIMED".equals(match.status())
            )
            .sorted(Comparator.comparing(Match::kickOff))
            .toList();
    }

    public List<Match> getUpcomingMatchesForTeams(List<Long> teamIds){

        Map<Long, Match> uniqueMatches = new HashMap<>();

        for(Long teamId : teamIds){

            List<Match> matches = getUpcomingMatches(teamId);

            for(Match match : matches){
                uniqueMatches.put(match.id(),match);
            }
        }
        return uniqueMatches.values()
            .stream()
            .sorted(Comparator.comparing(Match::kickOff))
            .toList();
    }

    @Transactional
    public int syncMatches(List<Long> teamIds) {
        
        List<Match> matches = getUpcomingMatchesForTeams(teamIds);
        List<MatchEntity> entities = matches.stream().map(MatchEntity::new).toList();

        matchRepository.deleteAllInBatch();
        matchRepository.saveAll(entities);

        return entities.size();
    }

    public List<Match> getStoredMatches() {

        return matchRepository.findByKickOffAfterOrderByKickOffAsc(Instant.now()).stream().map(MatchEntity::toMatch).toList();

    }

}
