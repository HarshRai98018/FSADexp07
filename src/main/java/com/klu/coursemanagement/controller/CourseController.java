package com.klu.coursemanagement.controller;

import com.klu.coursemanagement.entity.Course;
import com.klu.coursemanagement.payload.ApiResponse;
import com.klu.coursemanagement.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> addCourse(@RequestBody Course course) {
        if (!isValidCourse(course)) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Invalid course data", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        Course addedCourse = courseService.addCourse(course);
        if (addedCourse == null) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Course with this courseId already exists", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        return new ResponseEntity<>(
                new ApiResponse<>(true, "Course added successfully", addedCourse),
                HttpStatus.CREATED
        );
    }

    @PutMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Course>> updateCourse(@PathVariable Integer courseId, @RequestBody Course course) {
        if (!isValidCourseWithoutId(course)) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Invalid course data", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        Course updatedCourse = courseService.updateCourse(courseId, course);
        if (updatedCourse == null) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Course not found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        return ResponseEntity.ok(new ApiResponse<>(true, "Course updated successfully", updatedCourse));
    }

    @DeleteMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Void>> deleteCourse(@PathVariable Integer courseId) {
        boolean deleted = courseService.deleteCourse(courseId);
        if (!deleted) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Course not found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        return ResponseEntity.ok(new ApiResponse<>(true, "Course deleted successfully", null));
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable Integer courseId) {
        Course course = courseService.getCourseById(courseId);
        if (course == null) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Course not found", null),
                    HttpStatus.NOT_FOUND
            );
        }

        return ResponseEntity.ok(new ApiResponse<>(true, "Course fetched successfully", course));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> courses = courseService.getAllCourses();
        return ResponseEntity.ok(new ApiResponse<>(true, "Courses fetched successfully", courses));
    }

    @GetMapping("/search/{title}")
    public ResponseEntity<ApiResponse<List<Course>>> searchCourses(@PathVariable String title) {
        if (title == null || title.trim().isEmpty()) {
            return new ResponseEntity<>(
                    new ApiResponse<>(false, "Title is required for search", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        List<Course> courses = courseService.searchCoursesByTitle(title);
        return ResponseEntity.ok(new ApiResponse<>(true, "Search completed", courses));
    }

    private boolean isValidCourse(Course course) {
        return course != null
                && course.getCourseId() != null
                && course.getTitle() != null
                && !course.getTitle().trim().isEmpty()
                && course.getDuration() != null
                && !course.getDuration().trim().isEmpty()
                && course.getFee() != null
                && course.getFee() > 0;
    }

    private boolean isValidCourseWithoutId(Course course) {
        return course != null
                && course.getTitle() != null
                && !course.getTitle().trim().isEmpty()
                && course.getDuration() != null
                && !course.getDuration().trim().isEmpty()
                && course.getFee() != null
                && course.getFee() > 0;
    }
}
