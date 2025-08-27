package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.StudentDTO;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    @Transactional
    public StudentDTO updateStudent(Long id, Student student) {
        Student existing = studentRepository.findById(id).orElse(null);

        if (existing != null) {
            if (student.getName() != null && !student.getName().isBlank()) {
                existing.setName(student.getName());
            }
            if (student.getEmail() != null && !student.getEmail().isBlank()) {
                existing.setEmail(student.getEmail());
            }
            if (student.getPassword() != null && !student.getPassword().isBlank()) {
                existing.setPassword(student.getPassword());
            }
            if (student.getAge() != null) {
                existing.setAge(student.getAge());
            }

            Student saved = studentRepository.save(existing);

            // Convert to DTO (no password)
            StudentDTO dto = new StudentDTO();
            dto.setId(saved.getId());
            dto.setName(saved.getName());
            dto.setEmail(saved.getEmail());
            dto.setAge(saved.getAge());
            dto.setCourseIds(
                    saved.getCourses()
                            .stream()
                            .map(c -> c.getId())
                            .collect(Collectors.toSet())
            );

            return dto;
        }
        return null;
    }


    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    public Optional<Student> login(String email, String password) {
        return studentRepository.findByEmail(email)
                .filter(student -> student.getPassword().equals(password));
    }


    public StudentDTO enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        // Add course to student (owning side)
        student.getCourses().add(course);

        // No need to add student to course, JPA handles join table
        Student savedStudent = studentRepository.save(student);

        return toDTO(savedStudent);
    }

    public StudentDTO toDTO(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.setId(student.getId());
        dto.setName(student.getName());
        dto.setEmail(student.getEmail());
        dto.setAge(student.getAge());
        dto.setCourseIds(
                student.getCourses().stream()
                        .map(Course::getId)
                        .collect(Collectors.toSet())
        );
        return dto;
    }
}
