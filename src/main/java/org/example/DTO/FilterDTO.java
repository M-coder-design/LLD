package org.example.DTO;

import org.example.Entities.Location;
import org.example.Enums.Gender;
import org.example.Enums.INTEREST;

public class FilterDTO {
    Location location;
    Gender gender;
    INTEREST[] interests;
    public FilterDTO(Location location, Gender gender, INTEREST[] interests)
    {
        this.location = location;
        this.gender = gender;
        this.interests = interests;
    }
    public Location getLocation() {
        return location;
    }

    public Gender getGender() {
        return gender;
    }

    public INTEREST[] getInterests() {
        return interests;
    }
}
