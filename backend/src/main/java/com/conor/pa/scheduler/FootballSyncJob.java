package com.conor.pa.scheduler;

import com.conor.pa.service.FootballService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class FootballSyncJob {

    private final FootballService footballService;
    private final List<Long> teamIds;

    public FootballSyncJob(
            FootballService footballService,
            @Value("${football.followed-teams}")
            List<Long> teamIds) {

        this.footballService = footballService;
        this.teamIds = teamIds;
    }

    public synchronized int syncNow() {
        return footballService.syncMatches(teamIds);
    }

    @Scheduled(
        fixedDelayString = "${football.sync.interval-ms}",
        initialDelay = 5000
    )
    public void scheduledSync() {

        try {
            int count = syncNow();

            System.out.println("Synced " + count + " matches");

        } catch (Exception e) {
            System.err.println("Football synchronisation failed");
        }
    }
}