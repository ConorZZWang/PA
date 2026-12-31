package com.conor.pa.controller;

import com.conor.pa.model.Match;
import com.conor.pa.service.FootballService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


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
}
