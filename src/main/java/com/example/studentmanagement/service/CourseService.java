package com.example.studentmanagement.service;

import com.example.studentmanagement.dto.CourseDTO;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Student;
import com.example.studentmanagement.model.Teacher;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.TeacherRepository;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseService(CourseRepository courseRepository, TeacherRepository teacherRepository) {
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    // Add course and assign to teacher
    public Course addCourse(Course course, Long teacherId) {
        // Save the course first
        Course savedCourse = courseRepository.save(course);

        // Find teacher and update both sides of relationship
        teacherRepository.findById(teacherId).ifPresent(teacher -> {
            // Update teacher → course
            teacher.getCourses().add(savedCourse);

            // Update course → teacher
            savedCourse.getTeachers().add(teacher);

            // Save both sides
            teacherRepository.save(teacher);
            courseRepository.save(savedCourse);
        });

        return savedCourse;
    }


    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Delete course and remove from teacher courses
    public void deleteCourse(Long courseId) {
        Course course = courseRepository.findById(courseId).orElse(null);
        if (course != null) {
            // Remove from all teachers
            for (Teacher teacher : course.getTeachers()) {
                teacher.getCourses().remove(course);
            }
            courseRepository.delete(course);
        }
    }

    @Transactional(readOnly = true)
    public CourseDTO getCourseById(Long id) {
        Course course = courseRepository.findCourseById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        CourseDTO dto = new CourseDTO();
        dto.setId(course.getId());
        dto.setName(course.getName());
        dto.setDescription(course.getDescription());

        // Take snapshots to avoid ConcurrentModificationException
        Set<Student> studentsSnapshot = new HashSet<>(course.getStudents());
        Set<Teacher> teachersSnapshot = new HashSet<>(course.getTeachers());

        dto.setStudentIds(
                studentsSnapshot.stream()
                        .map(Student::getId)
                        .collect(Collectors.toSet())
        );

        dto.setTeacherIds(
                teachersSnapshot.stream()
                        .map(Teacher::getId)
                        .collect(Collectors.toSet())
        );

        return dto;
    }
}