package org.example.Services;

import org.example.DTO.FilterDTO;
import org.example.Entities.Profile;

import java.util.List;

public interface IFindPerfectProfileMatchService {
    Profile findNextProfile(Profile user, FilterDTO filterDTO);
    List<Profile> findNextProfileList(Profile user, FilterDTO filterDTO);
}
