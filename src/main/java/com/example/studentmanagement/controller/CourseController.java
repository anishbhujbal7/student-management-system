package com.example.studentmanagement.controller;

import com.example.studentmanagement.dto.CourseDTO;
import com.example.studentmanagement.model.Course;
import com.example.studentmanagement.model.Teacher;
import com.example.studentmanagement.repository.CourseRepository;
import com.example.studentmanagement.repository.TeacherRepository;
import com.example.studentmanagement.service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;
    private final CourseRepository courseRepository;
    private  final TeacherRepository teacherRepository;

    public CourseController(CourseService courseService, CourseRepository courseRepository, TeacherRepository teacherRepository) {
        this.courseService = courseService;
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    // Pass teacherId in URL or request param
    @PostMapping("/add/{teacherId}")
    public Course addCourse(@RequestBody Course course, @PathVariable Long teacherId) {
        return courseService.addCourse(course, teacherId);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }

    @PutMapping("/{courseId}/assign-teacher/{teacherId}")
    public ResponseEntity<String> assignCourseToTeacher(
            @PathVariable Long courseId,
            @PathVariable Long teacherId) {

        Optional<Course> courseOpt = courseRepository.findById(courseId);
        Optional<Teacher> teacherOpt = teacherRepository.findById(teacherId);

        if (courseOpt.isEmpty() || teacherOpt.isEmpty()) {
            return ResponseEntity.status(404).body("Course or Teacher not found");
        }

        Teacher teacher = teacherOpt.get();
        teacher.getCourses().add(courseOpt.get());
        teacherRepository.save(teacher);

        return ResponseEntity.ok("Course assigned to teacher successfully");
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseDTO> getCourseById(@PathVariable Long id) {
        return ResponseEntity.ok(courseService.getCourseById(id));
    }
}
