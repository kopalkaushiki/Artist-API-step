package com.kopalkaushiki.raga_step_hackathon.controller;

import com.kopalkaushiki.raga_step_hackathon.dto.BookingRequest;
import com.kopalkaushiki.raga_step_hackathon.dto.BookingResponse;
import com.kopalkaushiki.raga_step_hackathon.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;

    @Autowired
    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/allocate")
    public BookingResponse allocateArtist(@RequestBody BookingRequest request) {
        return bookingService.allocateArtist(request);
    }
}
