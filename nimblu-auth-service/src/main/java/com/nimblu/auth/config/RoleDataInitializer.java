
package com.nimblu.auth.config;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.nimblu.auth.entity.Role;
import com.nimblu.auth.repository.RoleRepository;

@Configuration
public class RoleDataInitializer {

    @Bean
    public CommandLineRunner initializeRoles(RoleRepository roleRepository) {

        return args -> {

            List<Role> defaultRoles = List.of(
                new Role("CUSTOMER", "Customer"),
                new Role("ADMIN", "Administrator"),
                new Role("SCHOOL", "School")
            );

            for (Role role : defaultRoles) {

                if (roleRepository.findByRoleCode(role.getRoleCode()).isEmpty()) {

                    roleRepository.save(role);

                    System.out.println(
                        "Role created: " + role.getRoleCode()
                    );
                }
            }
        };
    }
}
