package org.example.Decorators;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;
import org.example.Entities.ProfileManager;
import org.example.Interfaces.IProfileMatcher;

import java.util.List;
import java.util.Optional;

public class ProfileMatcher implements IProfileMatcher {
    private ProfileManager profileManager;
    public ProfileMatcher(ProfileManager profileManager)
    {
        this.profileManager = profileManager;
    }
    @Override
    public List<Profile> fetchProfiles(Optional<FilterDTO> filterDTO) {
        return profileManager.fetchProfiles();
    }
}
