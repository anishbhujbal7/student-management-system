package com.example.studentmanagement.dto;

import lombok.Data;
import java.util.Set;

@Data
public class CourseDTO {
    private Long id;
    private String name;
    private String description;
    private Set<Long> studentIds;
    private Set<Long> teacherIds;
}
