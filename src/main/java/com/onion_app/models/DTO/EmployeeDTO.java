package com.onion_app.models.DTO;

import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class EmployeeDTO {
    private String firstName;
    private String lastName;
    private String email;
    private int age;
    private Long phoneNumber;
    private String address;
    private UUID managerId;
    private UUID deptId;
}
