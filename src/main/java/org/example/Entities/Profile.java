package org.example.Entities;

import org.example.Enums.Gender;
import org.example.Enums.INTEREST;

import java.util.ArrayList;
import java.util.List;

public class Profile {
    private String username;
    private Gender gender;
    private List<INTEREST> interests;
    private Location location;
    private List<Profile> history;
    public Profile(String username, Gender gender, Location location)
    {
        this.username = username;
        this.gender = gender;
        this.location = location;
        this.interests = new ArrayList<>();
        this.history = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public Gender getGender() {
        return gender;
    }

    public List<INTEREST> getInterests() {
        return interests;
    }

    public Location getLocation() {
        return location;
    }

    public void addInterest(List<INTEREST> interests)
    {
        interests.addAll(interests);
    }
    public double getDistance(Location location)
    {
        return this.location.findDistance(location.getX(), location.getY());
    }
    public void storeProfile(Profile profile)
    {
        if(history.stream().anyMatch(p->p.getUsername()==profile.getUsername()))
        {
            System.out.println("This profile has already been visited....");
            return;
        }
        history.add(profile);
    }
    public void removeProfile(Profile profile)
    {
        System.out.println("Removing profile from history-----------");
        history.remove(profile);
    }
}
