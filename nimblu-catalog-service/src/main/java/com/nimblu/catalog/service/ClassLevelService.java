
package com.nimblu.catalog.service;

import java.util.List;

import com.nimblu.catalog.dto.request.ClassLevelRequestDto;
import com.nimblu.catalog.dto.response.ClassLevelResponseDto;

public interface ClassLevelService {

    ClassLevelResponseDto createClassLevel(ClassLevelRequestDto request);

    ClassLevelResponseDto getClassLevelByCode(String classCode);

    List<ClassLevelResponseDto> getAllClassLevels();
    
    List<ClassLevelResponseDto> getPublicClassLevels();

    ClassLevelResponseDto updateClassLevel(String classCode, ClassLevelRequestDto request);

    void deactivateClassLevel(String classCode);
}
