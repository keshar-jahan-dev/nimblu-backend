package com.nimblu.catalog.service.impl;

import java.util.List;
import com.nimblu.catalog.dto.request.AgeGroupRequestDto;
import com.nimblu.catalog.dto.response.AgeGroupResponseDto;
import com.nimblu.catalog.repository.AgeGroupRepository;
import com.nimblu.catalog.service.AgeGroupService;
import org.springframework.stereotype.Service;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import com.nimblu.catalog.entity.AgeGroup;
import com.nimblu.catalog.exception.ResourceAlreadyExistsException;
import com.nimblu.catalog.exception.ResourceNotFoundException;


@Service
public class AgeGroupServiceImpl implements AgeGroupService 
{
	
	 private final AgeGroupRepository ageGroupRepository;

	    public AgeGroupServiceImpl(AgeGroupRepository ageGroupRepository) 
	    {
	        this.ageGroupRepository = ageGroupRepository;
	    }

	    
	    // create age group 
	    
	    
	    @Override
	    @Transactional
	    public AgeGroupResponseDto createAgeGroup(AgeGroupRequestDto request) {

	        if (ageGroupRepository.existsByName(request.getName())) {
	            throw new ResourceAlreadyExistsException(
	                    "Age group name already exists: " + request.getName()
	            );
	        }

	        if (request.getMinAge() > request.getMaxAge()) {
	            throw new IllegalArgumentException(
	                    "Minimum age cannot be greater than maximum age"
	            );
	        }

	        AgeGroup ageGroup = new AgeGroup();

	        ageGroup.setAgeGroupCode(
	                "AGE-" + UUID.randomUUID().toString()
	                        .substring(0, 8).toUpperCase()
	        );

	        ageGroup.setName(request.getName());
	        ageGroup.setMinAge(request.getMinAge());
	        ageGroup.setMaxAge(request.getMaxAge());
	        ageGroup.setDescription(request.getDescription());
	        ageGroup.setActive(true);

	        AgeGroup savedAgeGroup = ageGroupRepository.save(ageGroup);

	        AgeGroupResponseDto response = new AgeGroupResponseDto();

	        response.setId(savedAgeGroup.getId());
	        response.setAgeGroupCode(savedAgeGroup.getAgeGroupCode());
	        response.setName(savedAgeGroup.getName());
	        response.setMinAge(savedAgeGroup.getMinAge());
	        response.setMaxAge(savedAgeGroup.getMaxAge());
	        response.setDescription(savedAgeGroup.getDescription());
	        response.setActive(savedAgeGroup.isActive());
	        response.setCreatedAt(savedAgeGroup.getCreatedAt());
	        response.setUpdatedAt(savedAgeGroup.getUpdatedAt());

	        return response;
	    }

		
		
		
		
		
		// age group by code
	    @Override
	    @Transactional(readOnly = true)
	    public AgeGroupResponseDto getAgeGroupByCode(String ageGroupCode) {

	        AgeGroup ageGroup = ageGroupRepository.findByAgeGroupCode(ageGroupCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Age group not found with code: " + ageGroupCode
	                ));

	        AgeGroupResponseDto response = new AgeGroupResponseDto();

	        response.setId(ageGroup.getId());
	        response.setAgeGroupCode(ageGroup.getAgeGroupCode());
	        response.setName(ageGroup.getName());
	        response.setMinAge(ageGroup.getMinAge());
	        response.setMaxAge(ageGroup.getMaxAge());
	        response.setDescription(ageGroup.getDescription());
	        response.setActive(ageGroup.isActive());
	        response.setCreatedAt(ageGroup.getCreatedAt());
	        response.setUpdatedAt(ageGroup.getUpdatedAt());

	        return response;
	    }
		
		
	    
	    
	    // get all age group 
		
		

	    @Override
	    @Transactional(readOnly = true)
	    public List<AgeGroupResponseDto> getAllAgeGroups() {

	        List<AgeGroup> ageGroups = ageGroupRepository.findAll();

	        return ageGroups.stream()
	                .map(ageGroup -> {

	                    AgeGroupResponseDto response = new AgeGroupResponseDto();

	                    response.setId(ageGroup.getId());
	                    response.setAgeGroupCode(ageGroup.getAgeGroupCode());
	                    response.setName(ageGroup.getName());
	                    response.setMinAge(ageGroup.getMinAge());
	                    response.setMaxAge(ageGroup.getMaxAge());
	                    response.setDescription(ageGroup.getDescription());
	                    response.setActive(ageGroup.isActive());
	                    response.setCreatedAt(ageGroup.getCreatedAt());
	                    response.setUpdatedAt(ageGroup.getUpdatedAt());

	                    return response;
	                })
	                .toList();
	    }
		
		
		

	    @Override
	    @Transactional
	    public AgeGroupResponseDto updateAgeGroup(
	            String ageGroupCode,
	            AgeGroupRequestDto request) {

	        AgeGroup ageGroup = ageGroupRepository.findByAgeGroupCode(ageGroupCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Age group not found with code: " + ageGroupCode
	                ));

	        if (!ageGroup.getName().equalsIgnoreCase(request.getName())
	                && ageGroupRepository.existsByName(request.getName())) {

	            throw new ResourceAlreadyExistsException(
	                    "Age group name already exists: " + request.getName()
	            );
	        }

	        if (request.getMinAge() > request.getMaxAge()) {
	            throw new IllegalArgumentException(
	                    "Minimum age cannot be greater than maximum age"
	            );
	        }

	        ageGroup.setName(request.getName());
	        ageGroup.setMinAge(request.getMinAge());
	        ageGroup.setMaxAge(request.getMaxAge());
	        ageGroup.setDescription(request.getDescription());

	        AgeGroup updatedAgeGroup = ageGroupRepository.save(ageGroup);

	        AgeGroupResponseDto response = new AgeGroupResponseDto();

	        response.setId(updatedAgeGroup.getId());
	        response.setAgeGroupCode(updatedAgeGroup.getAgeGroupCode());
	        response.setName(updatedAgeGroup.getName());
	        response.setMinAge(updatedAgeGroup.getMinAge());
	        response.setMaxAge(updatedAgeGroup.getMaxAge());
	        response.setDescription(updatedAgeGroup.getDescription());
	        response.setActive(updatedAgeGroup.isActive());
	        response.setCreatedAt(updatedAgeGroup.getCreatedAt());
	        response.setUpdatedAt(updatedAgeGroup.getUpdatedAt());

	        return response;
	    }
	    
	    
		
		
		

	    @Override
	    @Transactional
	    public void deactivateAgeGroup(String ageGroupCode) {

	        AgeGroup ageGroup = ageGroupRepository.findByAgeGroupCode(ageGroupCode)
	                .orElseThrow(() -> new ResourceNotFoundException(
	                        "Age group not found with code: " + ageGroupCode
	                ));

	        if (!ageGroup.isActive()) {
	            throw new IllegalArgumentException(
	                    "Age group is already inactive: " + ageGroupCode
	            );
	        }

	        ageGroup.setActive(false);

	        ageGroupRepository.save(ageGroup);
	    }


		
	    
	    
	    
	    @Override
	    @Transactional(readOnly = true)
	    public List<AgeGroupResponseDto> getPublicAgeGroups() {

	        List<AgeGroup> ageGroups =
	                ageGroupRepository.findAllByActiveTrue();

	        return ageGroups.stream()
	                .map(ageGroup -> {

	                    AgeGroupResponseDto response = new AgeGroupResponseDto();

	                    response.setId(ageGroup.getId());
	                    response.setAgeGroupCode(ageGroup.getAgeGroupCode());
	                    response.setName(ageGroup.getName());
	                    response.setMinAge(ageGroup.getMinAge());
	                    response.setMaxAge(ageGroup.getMaxAge());
	                    response.setDescription(ageGroup.getDescription());
	                    response.setActive(ageGroup.isActive());
	                    response.setCreatedAt(ageGroup.getCreatedAt());
	                    response.setUpdatedAt(ageGroup.getUpdatedAt());

	                    return response;
	                })
	                .toList();
	    }


	
	
	
	
	
}
