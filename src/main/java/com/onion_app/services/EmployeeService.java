package com.onion_app.services;

import com.onion_app.models.DTO.EmployeeDTO;
import com.onion_app.models.entities.Department;
import com.onion_app.models.entities.Employee;
import com.onion_app.repositories.DepartmentRepository;
import com.onion_app.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    public UUID createEmployee(EmployeeDTO employee) {
        Employee manager;
        Department department;
        if(employee.getManagerId() != null) {
            manager = employeeRepository.findById(employee.getManagerId())
                    .orElseThrow(() -> new RuntimeException("Manager not found"));
        } else {
             manager = null;
        }

        if(employee.getDeptId() != null) {
             department = departmentRepository.findById(employee.getDeptId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
        } else {
             department = null;
        }

        Employee newEmployee = new Employee(
                UUID.randomUUID(),
                employee.getFirstName(),
                employee.getLastName(),
                employee.getAge(),
                employee.getEmail(),
                employee.getPhoneNumber(),
                manager,
                department
        );
        Employee savedEmployee = employeeRepository.save(newEmployee);
        return savedEmployee.getEmployeeId();
    }

    public Employee getEmployeeById(UUID employeeId) {
        return employeeRepository.findById(employeeId).orElse(null);
    }

    public boolean deleteEmployee(UUID employeeId) {
        boolean deleted = false;
        if (employeeRepository.existsById(employeeId)) {
            employeeRepository.deleteById(employeeId);
            deleted = !employeeRepository.existsById(employeeId);
        }
        return deleted;
    }

    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }

    public Employee updateEmployee(UUID employeeId, Employee updatedEmployee) {
        return employeeRepository.findById(employeeId).map(employee -> {
            employee.setFirstName(updatedEmployee.getFirstName());
            employee.setLastName(updatedEmployee.getLastName());
            employee.setAge(updatedEmployee.getAge());
            employee.setEmail(updatedEmployee.getEmail());
            employee.setPhoneNumber(updatedEmployee.getPhoneNumber());
//            employee.setManagerId(updatedEmployee.getManagerId());
//            employee.setDeptId(updatedEmployee.getDeptId());
            return employeeRepository.save(employee);
        }).orElse(null);
    }
}
