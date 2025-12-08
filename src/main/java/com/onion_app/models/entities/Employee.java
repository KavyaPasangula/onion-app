package com.onion_app.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class Employee {
    @Id
    private UUID employeeId;
    private String firstName;
    private String lastName;
    private int age;
    @Column(nullable = false)
    private String email;
    private Long phoneNumber;
    @ManyToOne
    @JoinColumn(name = "managerId", referencedColumnName = "employeeId", nullable = false)
    private Employee manager;
    @ManyToOne
    @JoinColumn(name = "deptId", referencedColumnName = "deptId", nullable = false)
    private Department department;

    public Employee(){}

    public Employee(UUID employeeId, String firstName, String lastName, int age, String email, Long phoneNumber, Employee manager, Department department) {
        this.employeeId = employeeId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.manager = manager;
        this.department = department;
    }
}
