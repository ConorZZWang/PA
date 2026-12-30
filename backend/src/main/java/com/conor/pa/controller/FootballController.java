package com.conor.pa.controller;

import com.conor.pa.model.Match;
import com.conor.pa.service.FootballService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/football")
public class FootballController {
    
    private final FootballService footballService;

    public FootballController(FootballService footballService) {
        this.footballService = footballService;
    }
}
