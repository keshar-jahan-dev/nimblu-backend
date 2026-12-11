
package com.nimblu.auth.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.nimblu.auth.dto.UserResponseDto;



public interface AdminService {

    Page<UserResponseDto> getAllUsers(Pageable pageable);

    UserResponseDto getUserByCode(String userCode);

    void deactivateUser(String userCode);

    void activateUser(String userCode);
}
