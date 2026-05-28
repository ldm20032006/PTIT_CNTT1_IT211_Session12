package com.example.demo.jws_session12_bai2.service;

import com.example.demo.jws_session12_bai2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);

    private final List<Course> courses = new ArrayList<>();
    private Long nextId = 1L;

    public List<Course> getAllCourses() {
        return courses;
    }

    public Course getCourseById(Long id) {
        return courses.stream()
                .filter(course -> course.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> courseNotFound(id));
    }

    public Course createCourse(Course course) {
        course.setId(nextId++);
        courses.add(course);
        logger.info("Created course successfully with id={}", course.getId());
        return course;
    }

    public Course updateCourse(Long id, Course courseDetails) {
        Course existingCourse = getCourseById(id);

        existingCourse.setCourseName(courseDetails.getCourseName());
        existingCourse.setInstructor(courseDetails.getInstructor());
        existingCourse.setDurationHours(courseDetails.getDurationHours());
        existingCourse.setFee(courseDetails.getFee());

        logger.info("Updated course successfully with id={}", id);
        return existingCourse;
    }

    public void deleteCourse(Long id) {
        Course existingCourse = getCourseById(id);
        courses.remove(existingCourse);
    }

    private RuntimeException courseNotFound(Long id) {
        logger.warn("Course not found with id={}", id);
        return new RuntimeException("Course not found with id: " + id);
    }
}
