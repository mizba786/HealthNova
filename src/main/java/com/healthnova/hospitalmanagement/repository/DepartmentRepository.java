package com.healthnova.hospitalmanagement.repository;

import com.healthnova.hospitalmanagement.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepository
        extends JpaRepository<Department, Long> {

    Department findByDepartmentId(String departmentId);

    Department findByDepartmentName(String departmentName);

    List<Department> findByStatus(String status);

}