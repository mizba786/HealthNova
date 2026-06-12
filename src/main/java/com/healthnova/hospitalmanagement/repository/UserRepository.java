package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

    User findByEmail(String email);
    User findByRole(String role);
}