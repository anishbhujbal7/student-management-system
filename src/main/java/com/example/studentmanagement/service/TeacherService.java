package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.TeacherDTO;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Teacher;
import com.example.studentmanagement.repository.TeacherRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TeacherService {
    private final TeacherRepository teacherRepository;

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    public Teacher addTeacher(Teacher teacher) {
        return teacherRepository.save(teacher);
    }

    public Optional<Teacher> login(String email, String password) {
        return teacherRepository.findByEmail(email)
                .filter(teacher -> teacher.getPassword().equals(password));
    }

//    so what we are trying say here is
//    “Start a transaction for this method and keep the Hibernate session open until it finishes.”
    @Transactional(readOnly = true)
    public TeacherDTO getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found"));

        TeacherDTO dto = new TeacherDTO();
        dto.setId(teacher.getId());
        dto.setName(teacher.getName());
        dto.setEmail(teacher.getEmail());

        // This triggers lazy load once, then collects safely
        dto.setCourseIds(
                teacher.getCourses()
                        .stream()
                        .map(course -> course.getId())
                        .collect(Collectors.toSet())
        );

        return dto;
    }

    public Teacher updateTeacher(Long id, Teacher teacher) {
        Teacher existing = teacherRepository.findById(id).orElse(null);

        if (existing != null) {
            if (teacher.getName() != null && !teacher.getName().isEmpty()) {
                existing.setName(teacher.getName());
            }
            if (teacher.getEmail() != null && !teacher.getEmail().isEmpty()) {
                existing.setEmail(teacher.getEmail());
            }
            if (teacher.getPassword() != null && !teacher.getPassword().isEmpty()) {
                existing.setPassword(teacher.getPassword());
            }
            // If you also want to update courses (optional)
            if (teacher.getCourses() != null && !teacher.getCourses().isEmpty()) {
                existing.setCourses(teacher.getCourses());
            }

            return teacherRepository.save(existing);
        }

        return null;
    }
}
