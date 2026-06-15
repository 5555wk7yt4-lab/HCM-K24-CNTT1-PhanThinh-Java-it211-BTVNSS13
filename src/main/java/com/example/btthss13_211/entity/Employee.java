package com.example.btthss13_211.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
@Table(name="employee")
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @Column(name = "Employee_Id")
    private long employeeId;
    @Column(name ="Full_Name" )
    private String fullName;
    private String department;
    private double salary;
}
