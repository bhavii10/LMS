//package com.example.lms_backend.repository;
//
//import com.example.lms_backend.model.Course;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface CourseRepository extends JpaRepository<Course, Long> {}


//package com.example.lms_backend.repository;
//
//import com.example.lms_backend.model.Course;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//
//public interface CourseRepository extends JpaRepository<Course, Long> {
//    List<Course> findByInstructor(String email); // matches String field
//}


package com.example.lms_backend.repository;

import com.example.lms_backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByInstructorEmail(String instructorEmail);
}



