package com.kopalkaushiki.raga_step_hackathon.repository;

import com.kopalkaushiki.raga_step_hackathon.model.Concert;

public interface ConcertRepository {

    Concert getConcertById(Long concertId);

}
