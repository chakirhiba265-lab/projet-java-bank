package com.smartbank.model;

import jakarta.persistence.*;
import org.hibernate.annotations.Generated;
import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "employees")
public class employe {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String employee_code;
    private String position;
    public UUID getId() { return id; }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
}
