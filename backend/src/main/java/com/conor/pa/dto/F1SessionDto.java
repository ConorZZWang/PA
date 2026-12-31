package com.conor.pa.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.Instant;

@JsonIgnoreProperties(ignoreUnknown = true)
public record F1SessionDto(

    @JsonProperty("session_key")
    Long id,

    @JsonProperty("session_name")
    String sessionName,

    @JsonProperty("country_name")
    String country,

    @JsonProperty("circuit_short_name")
    String circuit,

    @JsonProperty("date_start")
    Instant startTime,

    @JsonProperty("date_end")
    Instant endTime,

    @JsonProperty("is_cancelled")
    Boolean cancelled

) {}