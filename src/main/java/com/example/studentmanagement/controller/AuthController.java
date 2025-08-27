package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.LoginRequest;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.Teacher;
import com.example.studentmanagement.repository.StudentRepository;
import com.example.studentmanagement.repository.TeacherRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;

    public AuthController(StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequest request) {
        Optional<Student> student = studentRepository.findByEmailAndPassword(
                request.getEmail(), request.getPassword()
        );

        if (student.isPresent()) {
            return ResponseEntity.ok("Student login successful (ID: " + student.get().getId() + ")");
        }

        Optional<Teacher> teacher = teacherRepository.findByEmailAndPassword(
                request.getEmail(), request.getPassword()
        );

        if (teacher.isPresent()) {
            return ResponseEntity.ok("Teacher login successful (ID: " + teacher.get().getId() + ")");
        }

        return ResponseEntity.status(401).body("Invalid email or password");
    }
}
