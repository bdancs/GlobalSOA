package com.jobmatch.config;

import com.jobmatch.domain.entity.Role;
import com.jobmatch.domain.enums.RoleName;
import com.jobmatch.domain.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initRoles(RoleRepository roleRepository) {
        return args -> {

            if (roleRepository.findByName(RoleName.ROLE_ADMIN).isEmpty()) {
                roleRepository.save(new Role(RoleName.ROLE_ADMIN));
            }
            if (roleRepository.findByName(RoleName.ROLE_COMPANY).isEmpty()) {
                roleRepository.save(new Role(RoleName.ROLE_COMPANY));
            }
            if (roleRepository.findByName(RoleName.ROLE_CANDIDATE).isEmpty()) {
                roleRepository.save(new Role(RoleName.ROLE_CANDIDATE));
            }

            System.out.println("\n✔ Roles criadas/verificadas automaticamente!\n");
        };
    }
}
