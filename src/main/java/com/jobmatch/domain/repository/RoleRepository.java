package com.jobmatch.domain.repository;

import com.jobmatch.domain.entity.Role;
import com.jobmatch.domain.enums.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleName name);
}
