package com.example.studentmanagement.dto;

import lombok.Data;

import java.util.Set;

@Data
public class StudentDTO {
    private Long id;
    private String name;
    private String email;
    private Integer age;
    private Set<Long> courseIds;
}
