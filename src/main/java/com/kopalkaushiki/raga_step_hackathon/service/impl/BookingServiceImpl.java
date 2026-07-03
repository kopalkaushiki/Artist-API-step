package com.kopalkaushiki.raga_step_hackathon.service.impl;

import com.kopalkaushiki.raga_step_hackathon.dto.BookingRequest;
import com.kopalkaushiki.raga_step_hackathon.dto.BookingResponse;
import com.kopalkaushiki.raga_step_hackathon.repository.BookingRepository;
import com.kopalkaushiki.raga_step_hackathon.service.ArtistService;
import com.kopalkaushiki.raga_step_hackathon.service.BookingService;
import com.kopalkaushiki.raga_step_hackathon.service.ConcertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final ArtistService artistService;
    private final ConcertService concertService;

    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository,
                              ArtistService artistService,
                              ConcertService concertService) {

        this.bookingRepository = bookingRepository;
        this.artistService = artistService;
        this.concertService = concertService;
    }

    @Override
    public BookingResponse allocateArtist(BookingRequest request) {

        // Invoke Artist Service
        artistService.getArtistById(request.getArtistId());

        // Invoke Concert Service
        concertService.getConcertById(request.getConcertId());

        // Invoke Booking Repository
        bookingRepository.allocateArtist(
                request.getConcertId(),
                request.getArtistId()
        );

        return new BookingResponse("Artist allocation request received successfully.");
    }
}
