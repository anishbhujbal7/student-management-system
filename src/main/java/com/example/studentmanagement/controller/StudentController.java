package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.LoginRequest;
import com.example.studentmanagement.dto.StudentDTO;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.service.StudentService;
import com.example.studentmanagement.service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentService studentService;
    private final TeacherService teacherService;

    public StudentController(StudentService studentService, TeacherService teacherService) {
        this.studentService = studentService;
        this.teacherService = teacherService;
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public Student addStudent(@RequestBody Student student) {
        return studentService.addStudent(student);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDTO> updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {

        StudentDTO updated = studentService.updateStudent(id, student);
        return (updated != null) ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }


    @PostMapping("{studentId}/course/{courseId}")
    public ResponseEntity<StudentDTO> enrollStudentInCourse(
            @PathVariable Long studentId,
            @PathVariable Long courseId) {
        StudentDTO updatedStudent = studentService.enrollStudentInCourse(studentId, courseId);
        return ResponseEntity.ok(updatedStudent);
    }
}

