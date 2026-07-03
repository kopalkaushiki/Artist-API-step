package com.kopalkaushiki.raga_step_hackathon.controller;

import com.kopalkaushiki.raga_step_hackathon.model.Concert;
import com.kopalkaushiki.raga_step_hackathon.service.ConcertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/concerts")
public class ConcertController {

    private final ConcertService concertService;

    @Autowired
    public ConcertController(ConcertService concertService) {
        this.concertService = concertService;
    }

    @GetMapping("/{concertId}")
    public Concert getConcert(@PathVariable Long concertId) {
        return concertService.getConcertById(concertId);
    }
}
