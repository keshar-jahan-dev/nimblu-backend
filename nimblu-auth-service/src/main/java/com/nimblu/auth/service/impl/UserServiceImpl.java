
package com.nimblu.auth.service.impl;

import java.util.Set;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.nimblu.auth.dto.RegisterRequestDto;
import com.nimblu.auth.dto.UserResponseDto;
import com.nimblu.auth.entity.Role;
import com.nimblu.auth.entity.User;
import com.nimblu.auth.exception.EmailAlreadyExistsException;
import com.nimblu.auth.exception.ResourceNotFoundException;
import com.nimblu.auth.repository.RoleRepository;
import com.nimblu.auth.repository.UserRepository;
import com.nimblu.auth.service.UserCodeGeneratorService;
import com.nimblu.auth.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepo;
    private final RoleRepository roleRepo;
    private final PasswordEncoder passwordEncoder;
    private final UserCodeGeneratorService userCodeGenerator;

    public UserServiceImpl(
            UserRepository userRepo,
            RoleRepository roleRepo,
            PasswordEncoder passwordEncoder, UserCodeGeneratorService userCodeGenerator) {

        this.userRepo = userRepo;
        this.roleRepo = roleRepo;
        this.passwordEncoder = passwordEncoder;
        this.userCodeGenerator = userCodeGenerator;
    }

    @Override
    public UserResponseDto registerUser(RegisterRequestDto request) {

        String email = request.getEmail().trim().toLowerCase();

        if (userRepo.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(
                "Email already registered"
            );
        }

        Role customerRole = roleRepo.findByRoleCode("CUSTOMER")
            .orElseThrow(() -> new RuntimeException(
                "CUSTOMER role not found in database"
            ));

        User user = new User();

        user.setName(request.getName().trim());
        user.setEmail(email);
        user.setPassword(
            passwordEncoder.encode(request.getPassword())
        );

        user.setRoles(Set.of(customerRole));
        user.setUserCode(
        	    userCodeGenerator.generateUserCode("CUSTOMER")
        	);

        User savedUser = userRepo.save(user);

        return new UserResponseDto(
        	    savedUser.getId(),
        	    savedUser.getUserCode(),
        	    savedUser.getName(),
        	    savedUser.getEmail(),
        	    savedUser.getRoles()
        	        .stream()
        	        .map(Role::getRoleCode)
        	        .toList(),
        	        savedUser.isActive()
        	);   
        }

    @Override
    public UserResponseDto getUserByEmail(String email) {

        User user = userRepo.findByEmail(
            email.trim().toLowerCase()
        ).orElseThrow(() -> new ResourceNotFoundException(
            "User not found with Email: " + email
        ));

        return new UserResponseDto(
        	    user.getId(),
        	    user.getUserCode(),
        	    user.getName(),
        	    user.getEmail(),
        	    user.getRoles()
        	        .stream()
        	        .map(Role::getRoleCode)
        	        .toList(),
        	        user.isActive()
        	);
        
        
        
    }
}
