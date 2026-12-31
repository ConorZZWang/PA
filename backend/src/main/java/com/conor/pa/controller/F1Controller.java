package com.conor.pa.controller;

import com.conor.pa.model.F1Session;
import com.conor.pa.service.F1Service;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/f1")
public class F1Controller {

    private final F1Service f1Service;

    public F1Controller(F1Service f1Service) {
        this.f1Service = f1Service;
    }

    @GetMapping("/sessions")
    public List<F1Session> getSessions(
            @RequestParam int year) {

        return f1Service.getSessions(year);
    }
}