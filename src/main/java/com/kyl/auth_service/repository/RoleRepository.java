package com.kyl.auth_service.repository;

import com.kyl.auth_service.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    boolean existsRoleByName(String name);
    Role findRoleByIdAndStatus(Long id, String status);
    Role findRoleByName(String name);
}
