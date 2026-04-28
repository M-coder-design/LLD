package org.example.Decorators;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;
import org.example.Interfaces.IProfileMatcher;

import java.util.*;

public class InterestProfileMatcher extends ProfileMatcherDecorator{
    public InterestProfileMatcher(IProfileMatcher profileMatcher)
    {
        super(profileMatcher);
    }
    @Override
    public List<Profile> fetchProfiles(Optional<FilterDTO> filterDTO) {
        if(filterDTO.isEmpty())
        {
            System.out.println("Cannot apply interest filter due to improper payload----");
            return profileMatcher.fetchProfiles(filterDTO);
        }
        System.out.println("Filtering with respect to interests--------");
        return profileMatcher.fetchProfiles(filterDTO).stream()
                .peek(profile -> profile.getInterests()
                        .addAll(Arrays.stream(filterDTO.get().getInterests())
                                .filter(i->!profile.getInterests().contains(i)).toList()))
                .toList();
    }
}
