package com.Project1.StudentMgmt.model;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class StudentResponse {
    private  String id;
    private String firstName;

    private String lastName;

    @Column(nullable = false, unique = true)
    private String email;

    private String course;




}
