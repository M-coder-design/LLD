package org.example.Decorators;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;
import org.example.Interfaces.IProfileMatcher;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class GenderProfileMatcher extends ProfileMatcherDecorator{
    public GenderProfileMatcher(IProfileMatcher profileMatcher)
    {
        super(profileMatcher);
    }

    @Override
    public List<Profile> fetchProfiles(Optional<FilterDTO> filterDTO) {
        if(filterDTO.isEmpty())
        {
            System.out.println("Cannot apply gender filter due to improper payload----");
            return profileMatcher.fetchProfiles(filterDTO);
        }
        System.out.println("Filtering with respect to gender--------");
        return profileMatcher.fetchProfiles(filterDTO).stream().
                filter(profile -> profile.getGender()==filterDTO.get().getGender())
                .toList();
    }
}
