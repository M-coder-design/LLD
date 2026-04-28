package org.example.Services;

import org.example.DTO.FilterDTO;
import org.example.Decorators.ProfileMatcher;
import org.example.Entities.Profile;
import org.example.Entities.ProfileManager;
import org.example.Interfaces.IProfileMatcher;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindPerfectProfileMatchService implements IFindPerfectProfileMatchService {
    private IProfileMatcher profileMatcher;
    public FindPerfectProfileMatchService(ProfileManager profileManager)
    {
        profileMatcher = new ProfileMatcher(profileManager);
    }

    public Profile findNextProfile(Profile user, FilterDTO filterDTO)
    {
        try {
            return profileMatcher.fetchProfiles(Optional.ofNullable(filterDTO)).stream()
                    .filter(p-> !Objects.equals(p.getUsername(), user.getUsername())).findFirst().get();
        } catch (NoSuchElementException e)
        {
            System.out.println("Next Profile is not available");
            return null;
        }
    }

    public List<Profile> findNextProfileList(Profile user, FilterDTO filterDTO)
    {
        return profileMatcher.fetchProfiles(Optional.ofNullable(filterDTO)).stream()
                .filter(p-> !Objects.equals(p.getUsername(), user.getUsername())).toList();
    }
}
