package com.kyl.auth_service.repository;

import com.kyl.auth_service.entity.Role;
import com.kyl.auth_service.entity.User;
import com.kyl.auth_service.entity.UserRole;
import com.kyl.auth_service.entity.UserRoleId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UserRoleId> {
    List<UserRole> findByUser(User user);
    List<UserRole> findByRole(Role role);
    List<UserRole> findByUserId(long userId);
}
