package com.ecommerce.reliable.repository;

import com.ecommerce.reliable.model.AppRole;
import com.ecommerce.reliable.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role,Long> {
    Optional<Role> findByRoleName(AppRole appRole);
}
