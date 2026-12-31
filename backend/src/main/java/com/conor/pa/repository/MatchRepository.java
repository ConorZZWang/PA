package com.conor.pa.repository;

import com.conor.pa.entity.MatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface MatchRepository
        extends JpaRepository<MatchEntity, Long> {

    List<MatchEntity>
        findByKickOffAfterOrderByKickOffAsc(Instant now);
}