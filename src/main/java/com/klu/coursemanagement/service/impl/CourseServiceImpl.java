package com.klu.coursemanagement.service.impl;

import com.klu.coursemanagement.entity.Course;
import com.klu.coursemanagement.repository.CourseRepository;
import com.klu.coursemanagement.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public Course addCourse(Course course) {
        if (courseRepository.existsById(course.getCourseId())) {
            return null;
        }
        return courseRepository.save(course);
    }

    @Override
    public Course updateCourse(Integer courseId, Course course) {
        Optional<Course> optionalCourse = courseRepository.findById(courseId);
        if (optionalCourse.isEmpty()) {
            return null;
        }

        Course existingCourse = optionalCourse.get();
        existingCourse.setTitle(course.getTitle());
        existingCourse.setDuration(course.getDuration());
        existingCourse.setFee(course.getFee());
        return courseRepository.save(existingCourse);
    }

    @Override
    public boolean deleteCourse(Integer courseId) {
        if (!courseRepository.existsById(courseId)) {
            return false;
        }
        courseRepository.deleteById(courseId);
        return true;
    }

    @Override
    public Course getCourseById(Integer courseId) {
        return courseRepository.findById(courseId).orElse(null);
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public List<Course> searchCoursesByTitle(String title) {
        return courseRepository.findByTitleContainingIgnoreCase(title);
    }
}
