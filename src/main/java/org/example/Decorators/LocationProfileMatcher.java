package org.example.Decorators;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;
import org.example.Interfaces.IProfileMatcher;

import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class LocationProfileMatcher extends ProfileMatcherDecorator {
    public LocationProfileMatcher(IProfileMatcher profileMatcher)
    {
        super(profileMatcher);
    }
    @Override
    public List<Profile> fetchProfiles(Optional<FilterDTO> filterDTO) {
        if(filterDTO.isPresent() && Objects.isNull(filterDTO.get().getLocation()))
        {
            System.out.println("Unable to apply location filter as location is null");
            return profileMatcher.fetchProfiles(filterDTO).stream()
                    .sorted(Comparator.comparing(profile ->
                        profile.getDistance(filterDTO.get().getLocation()))).toList();
        }
        return profileMatcher.fetchProfiles(filterDTO);
    }
}
