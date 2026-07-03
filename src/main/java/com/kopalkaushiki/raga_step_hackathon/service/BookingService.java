package com.kopalkaushiki.raga_step_hackathon.service;

import com.kopalkaushiki.raga_step_hackathon.dto.BookingRequest;
import com.kopalkaushiki.raga_step_hackathon.dto.BookingResponse;

public interface BookingService {

    BookingResponse allocateArtist(BookingRequest request);

}
