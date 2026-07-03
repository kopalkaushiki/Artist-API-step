package com.kopalkaushiki.raga_step_hackathon.repository.impl;

import com.kopalkaushiki.raga_step_hackathon.model.Concert;
import com.kopalkaushiki.raga_step_hackathon.repository.ConcertRepository;
import org.springframework.stereotype.Repository;

@Repository
public class ConcertRepositoryImpl implements ConcertRepository {

    @Override
    public Concert getConcertById(Long concertId) {

        switch (concertId.intValue()) {

            case 1:
                return new Concert(
                        1L,
                        "Corporate Night Chennai",
                        "2026-08-01",
                        "18:00",
                        "Chennai",
                        "Tamil Nadu",
                        "BALANCED",
                        "Singer-Male",
                        15000
                );

            case 2:
                return new Concert(
                        2L,
                        "Wedding Reception Chennai",
                        "2026-08-05",
                        "19:00",
                        "Chennai",
                        "Tamil Nadu",
                        "AVAILABILITY",
                        "Singer-Female",
                        12000
                );

            case 3:
                return new Concert(
                        3L,
                        "Infosys Annual Day",
                        "2026-08-08",
                        "18:30",
                        "Bangalore",
                        "Karnataka",
                        "BALANCED",
                        "Guitarist",
                        10000
                );

            case 4:
                return new Concert(
                        4L,
                        "Tech Summit",
                        "2026-08-10",
                        "17:00",
                        "Bangalore",
                        "Karnataka",
                        "AVAILABILITY",
                        "Drummer",
                        9000
                );

            case 5:
                return new Concert(
                        5L,
                        "Music Fest Hyderabad",
                        "2026-08-12",
                        "18:00",
                        "Hyderabad",
                        "Telangana",
                        "BALANCED",
                        "Keyboardist",
                        11000
                );

            case 6:
                return new Concert(
                        6L,
                        "Cultural Event Pune",
                        "2026-08-15",
                        "18:30",
                        "Pune",
                        "Maharashtra",
                        "AVAILABILITY",
                        "Flutist",
                        13000
                );

            case 7:
                return new Concert(
                        7L,
                        "Startup Meetup Mumbai",
                        "2026-08-18",
                        "19:00",
                        "Mumbai",
                        "Maharashtra",
                        "BALANCED",
                        "Tablist",
                        8000
                );

            case 8:
                return new Concert(
                        8L,
                        "Corporate Event Delhi",
                        "2026-08-20",
                        "18:00",
                        "Delhi",
                        "Delhi",
                        "AVAILABILITY",
                        "Singer-Male",
                        16000
                );

            case 9:
                return new Concert(
                        9L,
                        "Leadership Summit Kochi",
                        "2026-08-22",
                        "18:00",
                        "Kochi",
                        "Kerala",
                        "BALANCED",
                        "Singer-Female",
                        12000
                );

            case 10:
                return new Concert(
                        10L,
                        "Festival Mysore",
                        "2026-08-25",
                        "19:00",
                        "Mysore",
                        "Karnataka",
                        "AVAILABILITY",
                        "Guitarist",
                        10000
                );

            case 11:
                return new Concert(
                        11L,
                        "Concert Coimbatore",
                        "2026-08-28",
                        "18:00",
                        "Coimbatore",
                        "Tamil Nadu",
                        "BALANCED",
                        "Drummer",
                        9000
                );

            case 12:
                return new Concert(
                        12L,
                        "Corporate Vizag",
                        "2026-09-01",
                        "18:00",
                        "Visakhapatnam",
                        "Andhra Pradesh",
                        "AVAILABILITY",
                        "Keyboardist",
                        10000
                );

            case 13:
                return new Concert(
                        13L,
                        "Wedding Jaipur",
                        "2026-09-05",
                        "19:00",
                        "Jaipur",
                        "Rajasthan",
                        "BALANCED",
                        "Flutist",
                        14000
                );

            case 14:
                return new Concert(
                        14L,
                        "Festival Lucknow",
                        "2026-09-08",
                        "18:00",
                        "Lucknow",
                        "Uttar Pradesh",
                        "AVAILABILITY",
                        "Tablist",
                        8000
                );

            case 15:
                return new Concert(
                        15L,
                        "Corporate Chandigarh",
                        "2026-09-10",
                        "18:30",
                        "Chandigarh",
                        "Punjab",
                        "BALANCED",
                        "Singer-Male",
                        15000
                );

            case 16:
                return new Concert(
                        16L,
                        "Tech Event Indore",
                        "2026-09-12",
                        "18:00",
                        "Indore",
                        "Madhya Pradesh",
                        "AVAILABILITY",
                        "Singer-Female",
                        12000
                );

            case 17:
                return new Concert(
                        17L,
                        "Public Concert Goa",
                        "2026-09-15",
                        "19:00",
                        "Panaji",
                        "Goa",
                        "BALANCED",
                        "Guitarist",
                        12000
                );

            case 18:
                return new Concert(
                        18L,
                        "Music Night Surat",
                        "2026-09-18",
                        "18:00",
                        "Surat",
                        "Gujarat",
                        "AVAILABILITY",
                        "Drummer",
                        9000
                );

            case 19:
                return new Concert(
                        19L,
                        "Business Meet Nagpur",
                        "2026-09-20",
                        "18:00",
                        "Nagpur",
                        "Maharashtra",
                        "BALANCED",
                        "Keyboardist",
                        10000
                );

            case 20:
                return new Concert(
                        20L,
                        "Annual Function Patna",
                        "2026-09-25",
                        "18:00",
                        "Patna",
                        "Bihar",
                        "AVAILABILITY",
                        "Flutist",
                        13000
                );

            default:
                return null;
        }
    }
}
