package com.example.studentmanagement.dto;

import lombok.Data;
import java.util.Set;

@Data
public class TeacherDTO {
    private Long id;
    private String name;
    private String email;
    private Set<Long> courseIds;
}
