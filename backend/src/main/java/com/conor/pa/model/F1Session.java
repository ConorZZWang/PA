package com.conor.pa.model;

import java.time.Instant;

public record F1Session(
    Long id,
    String sessionName,
    String country,
    String circuit,
    Instant startTime,
    Instant endTime
) {}