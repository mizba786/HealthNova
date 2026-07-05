package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface UserRepository extends JpaRepository<User, Long> {
    List<User> findByRole(String role);
    User findByEmail(String email);

    boolean existsByEmail(String email);
    boolean existsByPhoneNumber(String phoneNumber);
    boolean existsByRole(String role);

}