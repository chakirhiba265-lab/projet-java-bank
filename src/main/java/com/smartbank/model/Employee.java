package com.smartbank.model;

import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "employees")
public class Employee {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @OneToOne @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "employee_code")
    private String employeeCode;

    private String position;

    public UUID getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public String getEmployeeCode() { return employeeCode; }
    public void setEmployeeCode(String code) { this.employeeCode = code; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}