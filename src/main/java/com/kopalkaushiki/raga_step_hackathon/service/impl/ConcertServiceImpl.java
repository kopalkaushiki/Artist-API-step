package com.kopalkaushiki.raga_step_hackathon.service.impl;

import com.kopalkaushiki.raga_step_hackathon.model.Concert;
import com.kopalkaushiki.raga_step_hackathon.repository.ConcertRepository;
import com.kopalkaushiki.raga_step_hackathon.service.ConcertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConcertServiceImpl implements ConcertService {

    private final ConcertRepository concertRepository;

    @Autowired
    public ConcertServiceImpl(ConcertRepository concertRepository) {
        this.concertRepository = concertRepository;
    }

    @Override
    public Concert getConcertById(Long concertId) {
        return concertRepository.getConcertById(concertId);
    }
}
