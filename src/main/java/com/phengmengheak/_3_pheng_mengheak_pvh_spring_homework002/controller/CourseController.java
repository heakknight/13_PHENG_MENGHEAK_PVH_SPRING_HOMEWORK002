package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.controller;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Instructor;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.CourseRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.response.ApiResponse;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.CourseService;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
public class CourseController {
    private final CourseService courseService;
    private final InstructorService instructorService;

    public CourseController(CourseService courseService, InstructorService instructorService) {
        this.courseService = courseService;
        this.instructorService = instructorService;
    }

    @Operation(summary = "Get all courses")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size){
        List<Course> courses = courseService.getAllCourses(page,size);
        ApiResponse<List<Course>> response = ApiResponse.<List<Course>>builder().success(true).status(HttpStatus.OK.value()).message("Courses fetched successfully!").payload(courses).timestamp(Instant.now()).build();
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get course by ID")
    @GetMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> getCourseById(@PathVariable("course-id") Long courseId){
        Course course = courseService.getCourseById(courseId);
        ApiResponse<Course> response;
        if(course != null){
            response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK.value()).message("Course fetch successfully!").payload(course).timestamp(Instant.now()).build();
        } else{
            response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Course NOT FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Create a new course")
    @PostMapping
    public ResponseEntity<ApiResponse<Course>> createCourse(@RequestBody CourseRequest courseRequest){
        Instructor instructor = instructorService.getInstructorById(courseRequest.getInstructorId());
        ApiResponse<Course> response;
        if(instructor == null){
            response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Instructor ID that given not FOUND!").payload(null).timestamp(Instant.now()).build();
        } else{
            Course course = courseService.createCourse(courseRequest);
            response = ApiResponse.<Course>builder().success(true).status(HttpStatus.CREATED.value()).message("Course create successfully!").payload(course).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Update course by ID")
    @PutMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> updateCourseById(@PathVariable("course-id") Long courseId,
                                                                @RequestBody CourseRequest courseRequest){
        Instructor instructor = instructorService.getInstructorById(courseRequest.getInstructorId());
        Course courseIdChecking = courseService.getCourseById(courseId);
        ApiResponse<Course> response;
        if(courseIdChecking == null){
            response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Course ID that given not FOUND!").payload(null).timestamp(Instant.now()).build();
        } else if(instructor == null){
            response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Instructor ID that given not FOUND!").payload(null).timestamp(Instant.now()).build();
        }else{
            Course course = courseService.updateCourseById(courseId,courseRequest);
            response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK.value()).message("Course updated successfully!").payload(course).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Delete course by ID")
    @DeleteMapping("/{course-id}")
    public ResponseEntity<ApiResponse<Course>> deleteCourseById(@PathVariable("course-id") Long courseId){
        Boolean course = courseService.deleteCourseById(courseId);
        ApiResponse<Course> response;
        if(course){
            response = ApiResponse.<Course>builder().success(true).status(HttpStatus.OK.value()).message("Course deleted successfully!").payload(null).timestamp(Instant.now()).build();
        } else{
            response = ApiResponse.<Course>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Course ID that given not FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
