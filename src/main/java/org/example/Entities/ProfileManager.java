package org.example.Entities;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ProfileManager {
    private List<Profile> profiles;
    private ProfileManager()
    {
        profiles = new ArrayList<>();
    }
    private static class Holder {
        private static final ProfileManager INSTANCE = new ProfileManager();
    }
    public static ProfileManager getInstance()
    {
        return Holder.INSTANCE;
    }
    public void registerProfile(Profile profile)
    {
        System.out.println(String.format("Registering new user : %s", profile.getUsername()));
        profiles.add(profile);
    }
    public List<Profile> fetchProfiles()
    {
        return profiles;
    }
    public Profile fetchProfileByUsername(String username)
    {
        return profiles.stream().filter(profile -> !Objects.equals(profile.getUsername(), username)).findFirst().get();
    }
}
