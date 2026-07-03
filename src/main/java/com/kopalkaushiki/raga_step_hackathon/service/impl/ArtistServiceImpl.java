package com.kopalkaushiki.raga_step_hackathon.service.impl;

import com.kopalkaushiki.raga_step_hackathon.model.Artist;
import com.kopalkaushiki.raga_step_hackathon.repository.ArtistRepository;
import com.kopalkaushiki.raga_step_hackathon.service.ArtistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ArtistServiceImpl implements ArtistService {

    private final ArtistRepository artistRepository;

    @Autowired
    public ArtistServiceImpl(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    @Override
    public Artist getArtistById(Long artistId) {
        return artistRepository.getArtistById(artistId);
    }
}
