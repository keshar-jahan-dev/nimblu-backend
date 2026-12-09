
package com.nimblu.auth.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nimblu.auth.dto.UserResponseDto;
import com.nimblu.auth.entity.Role;
import com.nimblu.auth.entity.User;
import com.nimblu.auth.exception.ResourceNotFoundException;
import com.nimblu.auth.repository.UserRepository;
import com.nimblu.auth.service.AdminService;

@Service
@Transactional(readOnly = true)
public class AdminServiceImpl implements AdminService
{

    private final UserRepository userRepository;

    public AdminServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<UserResponseDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToUserResponse)
                .toList();
    }

    
    
    private UserResponseDto mapToUserResponse(User user) {

        List<String> roles = user.getRoles()
                .stream()
                .map(role -> role.getRoleCode())
                .toList();

        return new UserResponseDto(
        	    user.getId(),
        	    user.getUserCode(),
        	    user.getName(),
        	    user.getEmail(),
        	    roles,
        	    user.isActive()
        	);
        
        
        
    }

	
    
    
    
    @Override
    public UserResponseDto getUserByCode(String userCode) 
    {

    	User user = userRepository.findByUserCode(userCode)
    	        .orElseThrow(() -> new ResourceNotFoundException(
    	                "User not found with code: " + userCode
    	        ));

        List<String> roles = user.getRoles()
                .stream()
                .map(Role::getRoleCode)
                .toList();

        return new UserResponseDto(
                user.getId(),
                user.getUserCode(),
                user.getName(),
                user.getEmail(),
                roles,
                user.isActive()
        );
    }



    
    
    @Override
    @Transactional
    public void deactivateUser(String userCode) {

        User user = userRepository.findByUserCode(userCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with code: " + userCode
                ));

        user.setActive(false);
    }
    
    
    

    @Override
    @Transactional
    public void activateUser(String userCode) {

        User user = userRepository.findByUserCode(userCode)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with code: " + userCode
                ));

        user.setActive(true);
    }
    
    
}
