package com.conor.pa.model;
import  java.time.Instant;
public record Match(
    Long id,
    String homeTeam,
    String awayTeam,
    Instant kickOff,
    String competition,
    String status
) {}