package com.conor.pa.service;

import com.conor.pa.client.F1ApiClient;
import com.conor.pa.dto.F1SessionDto;
import com.conor.pa.model.F1Session;

import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

@Service
public class F1Service {

    private final F1ApiClient f1ApiClient;

    public F1Service(F1ApiClient f1ApiClient) {
        this.f1ApiClient = f1ApiClient;
    }

    public List<F1Session> getSessions(int year) {

        F1SessionDto[] sessions =
                f1ApiClient.getSessions(year);

        if (sessions == null) {
            throw new IllegalStateException("Invalid F1 response");
        }

        return Arrays.stream(sessions)
                .filter(s -> s.startTime() != null)
                .filter(s -> !Boolean.TRUE.equals(s.cancelled()))
                .map(s -> new F1Session(
                    s.id(),
                    s.sessionName(),
                    s.country(),
                    s.circuit(),
                    s.startTime(),
                    s.endTime()
                ))
                .sorted(Comparator.comparing(F1Session::startTime))
                .toList();
    }
}