package com.conor.pa.entity;

import com.conor.pa.model.Match;
import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "football_matches")
public class MatchEntity {
    @Id 
    private Long id;

    private String homeTeam;
    private String awayTeam;
    private Instant kickOff;
    private String competition;
    private String status;

    protected MatchEntity() {}

    public MatchEntity(Match match){
        this.id = match.id();
        this.homeTeam = match.homeTeam();
        this.awayTeam = match.awayTeam();
        this.kickOff = match.kickOff();
        this.competition = match.competition();
        this.status = match.status();
    }

    public Match toMatch() {
        return new Match(
            id,
            homeTeam,
            awayTeam,
            kickOff,
            competition,
            status
        );
    }
}