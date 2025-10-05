package com.kyl.auth_service.repository;

import com.kyl.auth_service.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    boolean existsByName(String name);
    Permission findByIdAndStatus(Long id, String status);
}
