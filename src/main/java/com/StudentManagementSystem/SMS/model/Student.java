package com.StudentManagementSystem.SMS.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Student {
    @Id
    @Column(name="Stud_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int StudentId;

    @Column(name = "first_name")
    private String firstName;

    @Column(name="last_name")
    private String lastName;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private String Password;

}
