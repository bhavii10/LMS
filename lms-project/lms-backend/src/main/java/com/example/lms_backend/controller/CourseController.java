//package com.example.lms_backend.controller;
//
//import com.example.lms_backend.model.Course;
//import com.example.lms_backend.repository.CourseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/courses")
//@CrossOrigin(origins = "http://localhost:3000")
//public class CourseController {
//
//    @Autowired
//    private CourseRepository courseRepo;
//
//    @GetMapping
//    public List<Course> getAllCourses() {
//        return courseRepo.findAll();
//    }
//
//    @GetMapping("/{id}")
//    public Course getCourse(@PathVariable Long id) {
//        return courseRepo.findById(id).orElseThrow();
//    }
//
//    @PostMapping
//    public Course createCourse(@RequestBody Course course) {
//        return courseRepo.save(course);
//    }
//
//    @PutMapping("/{id}")
//    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
//        Course existing = courseRepo.findById(id).orElseThrow();
//        existing.setTitle(course.getTitle());
//        existing.setDescription(course.getDescription());
//        existing.setInstructor(course.getInstructor());
//        return courseRepo.save(existing);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteCourse(@PathVariable Long id) {
//        courseRepo.deleteById(id);
//        return "Course deleted";
//    }
//}



//package com.example.lms_backend.controller;
//
//import com.example.lms_backend.model.Course;
//import com.example.lms_backend.repository.CourseRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/courses")
//@CrossOrigin(origins = "http://localhost:3000")
//public class CourseController {
//
//    @Autowired
//    private CourseRepository courseRepo;
//
//    // Add new course
//    @PostMapping("/add")
//    public Course addCourse(@RequestBody Course course) {
//        return courseRepo.save(course);
//    }
//
//    // Get all courses for a teacher
//    @GetMapping("/teacher/{email}")
//    public List<Course> getCoursesByTeacher(@PathVariable String email) {
//        return courseRepo.findByInstructor(email);
//    }
//
//    // Optional: Delete a course
//    @DeleteMapping("/delete/{id}")
//    public void deleteCourse(@PathVariable Long id) {
//        courseRepo.deleteById(id);
//    }
//}


//package com.example.lms_backend.controller;
//
//import com.example.lms_backend.dto.CourseDTO;
//import com.example.lms_backend.model.Course;
//import com.example.lms_backend.model.User;
//import com.example.lms_backend.repository.CourseRepository;
//import com.example.lms_backend.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/courses")
//public class CourseController {
//
//    @Autowired
//    private CourseRepository courseRepo;
//
//    @Autowired
//    private UserRepository userRepo;
//
//    @PostMapping("/add")
//    public Course addCourse(@RequestBody CourseDTO dto) {
//        Course course = new Course();
//        course.setTitle(dto.getTitle());
//        course.setDescription(dto.getDescription());
//        course.setInstructor(dto.getInstructorEmail()); // save email as string
//        return courseRepo.save(course);
//    }
//
//    @GetMapping("/teacher/{email}")
//    public List<Course> getCoursesByTeacher(@PathVariable String email) {
//        return courseRepo.findByInstructor(email); // repository must have findByInstructor(String email)
//    }
//
//
//    // Delete a course
//    @DeleteMapping("/delete/{id}")
//    public void deleteCourse(@PathVariable Long id) {
//        courseRepo.deleteById(id);
//    }
//}
//
//



package com.example.lms_backend.controller;

import com.example.lms_backend.model.Course;
import com.example.lms_backend.service.CourseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "http://localhost:5173") // your React port
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<Course> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/teacher/{email}")
    public List<Course> getCoursesByInstructor(@PathVariable String email) {
        return courseService.getCoursesByInstructor(email);
    }

    @GetMapping("/{id}")
    public Course getCourseById(@PathVariable Long id) {
        return courseService.getCourseById(id).orElseThrow();
    }

    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course) {
        return courseService.addCourse(course);
    }

    @PutMapping("/{id}")
    public Course updateCourse(@PathVariable Long id, @RequestBody Course course) {
        return courseService.updateCourse(id, course);
    }

    @DeleteMapping("/{id}")
    public void deleteCourse(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}
