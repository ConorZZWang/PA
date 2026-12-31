package com.conor.pa.controller;

import com.conor.pa.model.Match;
import com.conor.pa.service.FootballService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;



@RestController
@RequestMapping("/api/football")
public class FootballController {

    private final FootballService footballService;

    public FootballController(FootballService footballService) {
        this.footballService = footballService;
    }

    @GetMapping("/matches")
    public List<Match> getMatchs(@RequestParam(required = false) String team){
        if (team == null || team.isBlank()){
            return footballService.getMatchs();
        }
        return footballService.getMathcesByTeam(team.trim());
    }

    @GetMapping(
        "/fixtures/{teamId}"
    )
    public List<Match> getRealMatches(@PathVariable long teamId){
        return footballService.getRealMatches(teamId);
    }

    @GetMapping("/upcoming")
    public List<Match> getUpcomingMatches(
            @RequestParam(defaultValue = "65,86")
            List<Long> teamIds) {

        return footballService.getUpcomingMatchesForTeams(teamIds);
    }

    @PostMapping("/sync")
    public Map<String, Integer> syncMatches(
            @RequestParam(defaultValue = "65,86")
            List<Long> teamIds) {

        int count = footballService.syncMatches(teamIds);

        return Map.of("synced", count);
    }

    @GetMapping("/stored")
    public List<Match> getStoredMatches() {
        return footballService.getStoredMatches();
    }
}
