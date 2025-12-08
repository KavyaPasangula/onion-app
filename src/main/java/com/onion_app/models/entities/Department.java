package com.onion_app.models.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class Department {
    @Id
    private UUID deptId;
    private String deptName;
//    @Column(insertable = false, updatable = false)
//    private UUID deptManagerId;
    @OneToOne
    @JoinColumn(name = "deptManagerId", referencedColumnName = "employeeId")
    private Employee deptManager;

    public Department(){}

    public Department(UUID deptId, String deptName) {
        this.deptId = deptId;
        this.deptName = deptName;
    }
}
