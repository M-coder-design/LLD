package org.example.Interfaces;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;

import java.util.List;
import java.util.Optional;

public interface IProfileMatcher {
    List<Profile> fetchProfiles(Optional<FilterDTO> filterDTO);
}
