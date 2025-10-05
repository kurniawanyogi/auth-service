package com.kyl.auth_service.repository;

import com.kyl.auth_service.entity.RolePermission;
import com.kyl.auth_service.entity.RolePermissionId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RolePermissionRepository extends JpaRepository<RolePermission, RolePermissionId> {
    List<RolePermission> findAllByRoleId(Long roleId);
    List<RolePermission> findByRole_IdIn(List<Long> roleIds);}
