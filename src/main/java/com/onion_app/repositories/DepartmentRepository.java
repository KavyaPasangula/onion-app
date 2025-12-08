package com.onion_app.repositories;

import com.onion_app.models.entities.Department;
import com.onion_app.models.entities.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface DepartmentRepository extends JpaRepository<Department, UUID> {
}
