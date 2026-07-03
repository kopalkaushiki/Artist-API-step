package com.kopalkaushiki.raga_step_hackathon.repository;

import com.kopalkaushiki.raga_step_hackathon.model.Artist;

public interface ArtistRepository {

    Artist getArtistById(Long artistId);

}