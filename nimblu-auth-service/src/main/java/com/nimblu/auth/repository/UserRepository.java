package com.nimblu.auth.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nimblu.auth.entity.User;

public interface UserRepository extends JpaRepository<User, UUID>
{
	Optional<User> findByEmail(String email);

boolean existsByEmail(String email);

Optional<User> findByUserCode(String userCode);
}
