package org.example.Entities;

import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class ProfileMapping {
    ConcurrentMap<Profile, Profile> profileMappings;

    private ProfileMapping()
    {
        profileMappings = new ConcurrentHashMap<>();
    }

    private static class Holder {
        private static final ProfileMapping instance = new ProfileMapping();
    }

    public static ProfileMapping getInstance()
    {
        return Holder.instance;
    }

    public boolean isPossibleToMap(Profile matchingUser)
    {
        if(profileMappings.keySet().stream().anyMatch(profile-> Objects.equals(profile.getUsername(), matchingUser.getUsername())))
        {
            System.out.println("Not possible to map user : " + matchingUser.getUsername());
            return false;
        }
        else if(profileMappings.values().stream().anyMatch(profile-> Objects.equals(profile.getUsername(), matchingUser.getUsername())))
        {
            System.out.println("Not possible to map user : " + matchingUser.getUsername());
            return false;
        }
        return true;
    }

    public void mapUser(Profile sender, Profile receiver)
    {
        if(!isPossibleToMap(sender) || !isPossibleToMap(receiver))
        {
            System.out.println("Not possible to map user : " + sender.getUsername() + " with " + receiver.getUsername());
            return;
        }
        profileMappings.put(sender, receiver);
        profileMappings.put(receiver, sender);
        System.out.println("Successfully mapped user : " + sender.getUsername() + " to " + receiver.getUsername());
    }
    public void deleteMapping(Profile sender, Profile receiver)
    {
        if(profileMappings.get())
    }
}
