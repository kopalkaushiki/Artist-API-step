package com.kopalkaushiki.raga_step_hackathon.controller;

import com.kopalkaushiki.raga_step_hackathon.model.Artist;
import com.kopalkaushiki.raga_step_hackathon.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/artists")
public class ArtistController {

    private final ArtistService artistService;

    @Autowired
    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping("/{artistId}")
    public Artist getArtist(@PathVariable Long artistId) {
        return artistService.getArtistById(artistId);
    }
}
