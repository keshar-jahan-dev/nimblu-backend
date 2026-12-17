package com.nimblu.catalog.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nimblu.catalog.dto.request.ClassLevelRequestDto;
import com.nimblu.catalog.dto.response.ClassLevelResponseDto;
import com.nimblu.catalog.repository.ClassLevelRepository;
import com.nimblu.catalog.service.ClassLevelService;
import java.util.UUID;
import org.springframework.transaction.annotation.Transactional;
import com.nimblu.catalog.entity.ClassLevel;
import com.nimblu.catalog.exception.ResourceAlreadyExistsException;
import com.nimblu.catalog.exception.ResourceNotFoundException;


@Service
public class ClassLevelServiceImpl implements ClassLevelService
{
	
	  private final ClassLevelRepository classLevelRepository;
	  
	  public ClassLevelServiceImpl(ClassLevelRepository classLevelRepository)
	  {
	        this.classLevelRepository = classLevelRepository;
	  }
	  
	  

	  @Override
	  @Transactional
	  public ClassLevelResponseDto createClassLevel(ClassLevelRequestDto request) 
	  {

	      if (classLevelRepository.existsByClassName(request.getClassName())) 
	      {
	          throw new ResourceAlreadyExistsException(
	                  "Class name already exists: " + request.getClassName()
	          );
	      }

	      if (classLevelRepository.existsByClassNumber(request.getClassNumber())) 
	      {
	          throw new ResourceAlreadyExistsException(
	                  "Class number already exists: " + request.getClassNumber()
	          );
	      }

	      ClassLevel classLevel = new ClassLevel();

	      classLevel.setClassCode("CLS-" + UUID.randomUUID()
	              .toString().substring(0, 8).toUpperCase());

	      classLevel.setClassName(request.getClassName());
	      classLevel.setClassNumber(request.getClassNumber());
	      classLevel.setDescription(request.getDescription());
	      classLevel.setActive(true);

	      ClassLevel savedClassLevel = classLevelRepository.save(classLevel);

	      ClassLevelResponseDto response = new ClassLevelResponseDto();

	      response.setId(savedClassLevel.getId());
	      response.setClassCode(savedClassLevel.getClassCode());
	      response.setClassName(savedClassLevel.getClassName());
	      response.setClassNumber(savedClassLevel.getClassNumber());
	      response.setDescription(savedClassLevel.getDescription());
	      response.setActive(savedClassLevel.isActive());
	      response.setCreatedAt(savedClassLevel.getCreatedAt());
	      response.setUpdatedAt(savedClassLevel.getUpdatedAt());

	      return response;
	  }
	  
	  
	  

	  @Override
	  @Transactional(readOnly = true)
	  public ClassLevelResponseDto getClassLevelByCode(String classCode) {

	      ClassLevel classLevel = classLevelRepository.findByClassCode(classCode)
	              .orElseThrow(() -> new ResourceNotFoundException(
	                      "Class level not found with code: " + classCode
	              ));

	      ClassLevelResponseDto response = new ClassLevelResponseDto();

	      response.setId(classLevel.getId());
	      response.setClassCode(classLevel.getClassCode());
	      response.setClassName(classLevel.getClassName());
	      response.setClassNumber(classLevel.getClassNumber());
	      response.setDescription(classLevel.getDescription());
	      response.setActive(classLevel.isActive());
	      response.setCreatedAt(classLevel.getCreatedAt());
	      response.setUpdatedAt(classLevel.getUpdatedAt());

	      return response;
	  }
	  
	  
	  
	  

	  @Override
	  @Transactional(readOnly = true)
	  public List<ClassLevelResponseDto> getAllClassLevels() 
	  {

	      List<ClassLevel> classLevels = classLevelRepository.findAll();

	      return classLevels.stream()
	              .map(classLevel -> {

	                  ClassLevelResponseDto response = new ClassLevelResponseDto();

	                  response.setId(classLevel.getId());
	                  response.setClassCode(classLevel.getClassCode());
	                  response.setClassName(classLevel.getClassName());
	                  response.setClassNumber(classLevel.getClassNumber());
	                  response.setDescription(classLevel.getDescription());
	                  response.setActive(classLevel.isActive());
	                  response.setCreatedAt(classLevel.getCreatedAt());
	                  response.setUpdatedAt(classLevel.getUpdatedAt());

	                  return response;

	              }).toList();
	  }
	  
	  
	  

	  
	  @Override
	  @Transactional
	  public ClassLevelResponseDto updateClassLevel(
	          String classCode, ClassLevelRequestDto request) {

	      ClassLevel classLevel = classLevelRepository.findByClassCode(classCode)
	              .orElseThrow(() -> new ResourceNotFoundException(
	                      "Class level not found with code: " + classCode
	              ));

	      if (!classLevel.getClassName().equalsIgnoreCase(request.getClassName())
	              && classLevelRepository.existsByClassName(request.getClassName())) {

	          throw new ResourceAlreadyExistsException(
	                  "Class name already exists: " + request.getClassName()
	          );
	      }

	      if (!classLevel.getClassNumber().equals(request.getClassNumber())
	              && classLevelRepository.existsByClassNumber(request.getClassNumber())) {

	          throw new ResourceAlreadyExistsException(
	                  "Class number already exists: " + request.getClassNumber()
	          );
	      }

	      classLevel.setClassName(request.getClassName());
	      classLevel.setClassNumber(request.getClassNumber());
	      classLevel.setDescription(request.getDescription());

	      ClassLevel updatedClassLevel = classLevelRepository.save(classLevel);

	      ClassLevelResponseDto response = new ClassLevelResponseDto();

	      response.setId(updatedClassLevel.getId());
	      response.setClassCode(updatedClassLevel.getClassCode());
	      response.setClassName(updatedClassLevel.getClassName());
	      response.setClassNumber(updatedClassLevel.getClassNumber());
	      response.setDescription(updatedClassLevel.getDescription());
	      response.setActive(updatedClassLevel.isActive());
	      response.setCreatedAt(updatedClassLevel.getCreatedAt());
	      response.setUpdatedAt(updatedClassLevel.getUpdatedAt());

	      return response;
	  }
	  
	  
	  

	  @Override
	  @Transactional
	  public void deactivateClassLevel(String classCode) {

	      ClassLevel classLevel = classLevelRepository.findByClassCode(classCode)
	              .orElseThrow(() -> new ResourceNotFoundException(
	                      "Class level not found with code: " + classCode
	              ));

	      if (!classLevel.isActive()) {
	          throw new IllegalArgumentException(
	                  "Class level is already inactive: " + classCode
	          );
	      }

	      classLevel.setActive(false);

	      classLevelRepository.save(classLevel);
	  }


	  
	  

	  @Override
	  @Transactional(readOnly = true)
	  public List<ClassLevelResponseDto> getPublicClassLevels() {

	      List<ClassLevel> classLevels =
	              classLevelRepository.findAllByActiveTrue();

	      return classLevels.stream()
	              .map(classLevel -> {

	                  ClassLevelResponseDto response = new ClassLevelResponseDto();

	                  response.setId(classLevel.getId());
	                  response.setClassCode(classLevel.getClassCode());
	                  response.setClassName(classLevel.getClassName());
	                  response.setClassNumber(classLevel.getClassNumber());
	                  response.setDescription(classLevel.getDescription());
	                  response.setActive(classLevel.isActive());
	                  response.setCreatedAt(classLevel.getCreatedAt());
	                  response.setUpdatedAt(classLevel.getUpdatedAt());

	                  return response;
	              })
	              .toList();
	  }
	  
	
	
	
}
