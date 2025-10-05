package com.kyl.auth_service.repository;

import com.kyl.auth_service.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    User findByEmailAndStatus(String email, String status);
    User findByPhoneNumber(String phoneNumber);
}
