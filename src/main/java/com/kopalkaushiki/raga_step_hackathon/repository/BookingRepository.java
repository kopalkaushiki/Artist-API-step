package com.kopalkaushiki.raga_step_hackathon.repository;

import com.kopalkaushiki.raga_step_hackathon.model.Booking;

public interface BookingRepository {

    Booking allocateArtist(Long concertId, Long artistId);

}
