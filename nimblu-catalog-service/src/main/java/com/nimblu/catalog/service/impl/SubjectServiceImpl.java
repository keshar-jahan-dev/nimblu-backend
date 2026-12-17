package com.nimblu.catalog.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nimblu.catalog.dto.request.SubjectRequestDto;
import com.nimblu.catalog.dto.response.SubjectResponseDto;
import com.nimblu.catalog.repository.SubjectRepository;
import com.nimblu.catalog.service.SubjectService;
import java.util.UUID;

import org.springframework.transaction.annotation.Transactional;

import com.nimblu.catalog.entity.Subject;
import com.nimblu.catalog.exception.ResourceAlreadyExistsException;
import com.nimblu.catalog.exception.ResourceNotFoundException;

@Service
public class SubjectServiceImpl implements SubjectService 
{

    private final SubjectRepository subjectRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository)
    {
        this.subjectRepository = subjectRepository;
    }

    
    @Override
    @Transactional
    public SubjectResponseDto createSubject(SubjectRequestDto request) {

        if (subjectRepository.existsByName(request.getName())) {
            throw new ResourceAlreadyExistsException(
                    "Subject name already exists: " + request.getName()
            );
        }

        Subject subject = new Subject();

        subject.setSubjectCode("SUB-" + UUID.randomUUID()
                .toString().substring(0, 8).toUpperCase());

        subject.setName(request.getName());
        subject.setDescription(request.getDescription());
        subject.setActive(true);

        Subject savedSubject = subjectRepository.save(subject);

        SubjectResponseDto response = new SubjectResponseDto();

        response.setId(savedSubject.getId());
        response.setSubjectCode(savedSubject.getSubjectCode());
        response.setName(savedSubject.getName());
        response.setDescription(savedSubject.getDescription());
        response.setActive(savedSubject.isActive());
        response.setCreatedAt(savedSubject.getCreatedAt());
        response.setUpdatedAt(savedSubject.getUpdatedAt());

        return response;
    }
    

    @Override
    @Transactional(readOnly = true)
    public SubjectResponseDto getSubjectByCode(String subjectCode) {

        Subject subject = subjectRepository.findBySubjectCode(subjectCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with code: " + subjectCode
                ));

        SubjectResponseDto response = new SubjectResponseDto();

        response.setId(subject.getId());
        response.setSubjectCode(subject.getSubjectCode());
        response.setName(subject.getName());
        response.setDescription(subject.getDescription());
        response.setActive(subject.isActive());
        response.setCreatedAt(subject.getCreatedAt());
        response.setUpdatedAt(subject.getUpdatedAt());

        return response;
    }
	
	
	
	

    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponseDto> getAllSubjects() {

        List<Subject> subjects = subjectRepository.findAll();

        return subjects.stream()
                .map(subject -> {

                    SubjectResponseDto response = new SubjectResponseDto();

                    response.setId(subject.getId());
                    response.setSubjectCode(subject.getSubjectCode());
                    response.setName(subject.getName());
                    response.setDescription(subject.getDescription());
                    response.setActive(subject.isActive());
                    response.setCreatedAt(subject.getCreatedAt());
                    response.setUpdatedAt(subject.getUpdatedAt());

                    return response;

                }).toList();
    }
	
	
    
	

    @Override
    @Transactional
    public SubjectResponseDto updateSubject(String subjectCode, SubjectRequestDto request) {

        Subject subject = subjectRepository.findBySubjectCode(subjectCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with code: " + subjectCode
                ));

        if (!subject.getName().equalsIgnoreCase(request.getName())
                && subjectRepository.existsByName(request.getName())) {

            throw new ResourceAlreadyExistsException(
                    "Subject name already exists: " + request.getName()
            );
        }

        subject.setName(request.getName());
        subject.setDescription(request.getDescription());

        Subject updatedSubject = subjectRepository.save(subject);

        SubjectResponseDto response = new SubjectResponseDto();

        response.setId(updatedSubject.getId());
        response.setSubjectCode(updatedSubject.getSubjectCode());
        response.setName(updatedSubject.getName());
        response.setDescription(updatedSubject.getDescription());
        response.setActive(updatedSubject.isActive());
        response.setCreatedAt(updatedSubject.getCreatedAt());
        response.setUpdatedAt(updatedSubject.getUpdatedAt());

        return response;
    }
    
    
    
    @Override
    @Transactional
    public void deactivateSubject(String subjectCode) {

        Subject subject = subjectRepository.findBySubjectCode(subjectCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Subject not found with code: " + subjectCode
                ));

        if (!subject.isActive()) {
            throw new IllegalArgumentException(
                    "Subject is already inactive: " + subjectCode
            );
        }

        subject.setActive(false);

        subjectRepository.save(subject);
    }


    @Override
    @Transactional(readOnly = true)
    public List<SubjectResponseDto> getPublicSubjects() {

        List<Subject> subjects = subjectRepository.findAllByActiveTrue();

        return subjects.stream()
                .map(subject -> {

                    SubjectResponseDto response = new SubjectResponseDto();

                    response.setId(subject.getId());
                    response.setSubjectCode(subject.getSubjectCode());
                    response.setName(subject.getName());
                    response.setDescription(subject.getDescription());
                    response.setActive(subject.isActive());
                    response.setCreatedAt(subject.getCreatedAt());
                    response.setUpdatedAt(subject.getUpdatedAt());

                    return response;
                })
                .toList();
    }

}