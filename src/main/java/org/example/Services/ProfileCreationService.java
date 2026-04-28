package org.example.Services;

import org.example.Entities.Profile;
import org.example.Entities.ProfileManager;
import org.example.Factory.ProfileCreationFactory;

public class ProfileCreationService implements IProfileCreationService {
    ProfileManager profileManager;
    public ProfileCreationService()
    {

    }

    public boolean createProfile()
    {
        try {
            Profile profile = ProfileCreationFactory.createProfile();
            profileManager = ProfileManager.getInstance();
            profileManager.registerProfile(profile);
            System.out.println("Successfully registered new profile-------");
        } catch (Exception e)
        {
            System.out.println(e.getMessage());
            return false;
        }
        return true;
    }
}
