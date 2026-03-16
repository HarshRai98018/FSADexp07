package com.klu.coursemanagement.service;

import com.klu.coursemanagement.entity.Course;

import java.util.List;

public interface CourseService {
    Course addCourse(Course course);

    Course updateCourse(Integer courseId, Course course);

    boolean deleteCourse(Integer courseId);

    Course getCourseById(Integer courseId);

    List<Course> getAllCourses();

    List<Course> searchCoursesByTitle(String title);
}
