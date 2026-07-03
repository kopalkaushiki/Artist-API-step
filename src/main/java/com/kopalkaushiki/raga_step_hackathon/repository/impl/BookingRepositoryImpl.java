package com.kopalkaushiki.raga_step_hackathon.repository.impl;

import com.kopalkaushiki.raga_step_hackathon.model.Booking;
import com.kopalkaushiki.raga_step_hackathon.repository.BookingRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;

@Repository
public class BookingRepositoryImpl implements BookingRepository {

    @Override
    public Booking allocateArtist(Long concertId, Long artistId) {

        return new Booking(
                1L,
                concertId,
                artistId,
                "PENDING",
                "LEVEL_1_SKELETON",
                LocalDate.now().toString()
        );
    }
}