
package com.nimblu.catalog.service;

import java.util.List;

import com.nimblu.catalog.dto.request.AgeGroupRequestDto;
import com.nimblu.catalog.dto.response.AgeGroupResponseDto;

public interface AgeGroupService {

    AgeGroupResponseDto createAgeGroup(AgeGroupRequestDto request);

    AgeGroupResponseDto getAgeGroupByCode(String ageGroupCode);

    List<AgeGroupResponseDto> getAllAgeGroups();

    AgeGroupResponseDto updateAgeGroup(String ageGroupCode, AgeGroupRequestDto request);

    void deactivateAgeGroup(String ageGroupCode);
    
    List<AgeGroupResponseDto> getPublicAgeGroups();
}
