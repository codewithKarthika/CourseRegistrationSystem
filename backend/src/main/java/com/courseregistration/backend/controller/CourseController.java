package com.courseregistration.backend.controller;

import com.courseregistration.backend.service.CourseService;
import com.courseregistration.backend.model.Course;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/courses")
    public List<Course> getAllCourses(){
        return courseService.getAllCourses();
    }

    @PostMapping("/courses")
    public Course addCourse(@RequestBody Course course){
        return courseService.addCourse(course);
    }

    @PutMapping("/courses/{id}")
    public Course updateCourse(@PathVariable("id")Long id,
                               @RequestBody Course updatedCourse){
        return courseService.updateCourse(id,updatedCourse);
    }

    @DeleteMapping("/courses/{id}")
    public void deleteCourseById(@PathVariable Long id){
        courseService.deleteCourse(id);
    }
}
