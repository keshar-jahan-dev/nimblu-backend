
package com.nimblu.catalog.service;

import java.util.List;

import com.nimblu.catalog.dto.request.SubjectRequestDto;
import com.nimblu.catalog.dto.response.SubjectResponseDto;

public interface SubjectService {

    SubjectResponseDto createSubject(SubjectRequestDto request);

    SubjectResponseDto getSubjectByCode(String subjectCode);

    List<SubjectResponseDto> getAllSubjects();

    SubjectResponseDto updateSubject(String subjectCode, SubjectRequestDto request);

    void deactivateSubject(String subjectCode);
}
