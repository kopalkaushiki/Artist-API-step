package com.kopalkaushiki.raga_step_hackathon.repository.impl;

import com.kopalkaushiki.raga_step_hackathon.model.Artist;
import com.kopalkaushiki.raga_step_hackathon.repository.ArtistRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ArtistRepositoryImpl implements ArtistRepository {

    @Override
    public Artist getArtistById(Long artistId) {

        switch (artistId.intValue()) {

            case 1:
                return new Artist(
                        1L,
                        "Arjun",
                        "Singer-Male",
                        "Chennai",
                        "Tamil Nadu",
                        12000,
                        true
                );

            case 2:
                return new Artist(
                        2L,
                        "Rahul",
                        "Singer-Male",
                        "Bangalore",
                        "Karnataka",
                        15000,
                        true
                );

            case 3:
                return new Artist(
                        3L,
                        "Priya",
                        "Singer-Female",
                        "Chennai",
                        "Tamil Nadu",
                        10000,
                        true
                );

            case 4:
                return new Artist(
                        4L,
                        "Megha",
                        "Singer-Female",
                        "Hyderabad",
                        "Telangana",
                        12000,
                        false
                );

            case 5:
                return new Artist(
                        5L,
                        "Karthik",
                        "Guitarist",
                        "Bangalore",
                        "Karnataka",
                        9000,
                        true
                );

            case 6:
                return new Artist(
                        6L,
                        "Vikram",
                        "Guitarist",
                        "Mumbai",
                        "Maharashtra",
                        11000,
                        true
                );

            case 7:
                return new Artist(
                        7L,
                        "Rohit",
                        "Drummer",
                        "Delhi",
                        "Delhi",
                        8500,
                        true
                );

            case 8:
                return new Artist(
                        8L,
                        "Amit",
                        "Drummer",
                        "Pune",
                        "Maharashtra",
                        9500,
                        false
                );

            case 9:
                return new Artist(
                        9L,
                        "Manoj",
                        "Keyboardist",
                        "Hyderabad",
                        "Telangana",
                        10000,
                        true
                );

            case 10:
                return new Artist(
                        10L,
                        "Suresh",
                        "Keyboardist",
                        "Chennai",
                        "Tamil Nadu",
                        11000,
                        true
                );

            case 11:
                return new Artist(
                        11L,
                        "Naveen",
                        "Flutist",
                        "Mysore",
                        "Karnataka",
                        12000,
                        true
                );

            case 12:
                return new Artist(
                        12L,
                        "Kiran",
                        "Flutist",
                        "Coimbatore",
                        "Tamil Nadu",
                        13000,
                        true
                );

            case 13:
                return new Artist(
                        13L,
                        "Ramesh",
                        "Tablist",
                        "Mumbai",
                        "Maharashtra",
                        7000,
                        true
                );

            case 14:
                return new Artist(
                        14L,
                        "Sanjay",
                        "Tablist",
                        "Jaipur",
                        "Rajasthan",
                        8000,
                        true
                );

            default:
                return null;
        }
    }
}
