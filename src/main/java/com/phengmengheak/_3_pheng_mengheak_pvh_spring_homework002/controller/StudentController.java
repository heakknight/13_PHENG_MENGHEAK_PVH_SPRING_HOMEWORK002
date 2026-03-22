package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.controller;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.StudentRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.response.ApiResponse;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.StudentCourseRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.CourseService;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.apache.ibatis.annotations.Delete;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;
    public final StudentCourseRepository studentCourseRepository;
    public final CourseService courseService;

    public StudentController(StudentService studentService, StudentCourseRepository studentCourseRepository, CourseService courseService) {
        this.studentService = studentService;
        this.studentCourseRepository = studentCourseRepository;
        this.courseService = courseService;
    }

    @Operation(summary = "Get all students")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents(@RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "10") Integer size){
        List<Student> students = studentService.getAllStudents(page,size);
        ApiResponse<List<Student>> response = ApiResponse.<List<Student>>builder().success(true).status(HttpStatus.OK.value()).message("Students fetched successfully!").payload(students).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Get student by ID")
    @GetMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable("student-id") Long studentId){
        Student student = studentService.getStudentById(studentId);
        ApiResponse<Student> response;
        if(student != null){
            response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK.value()).message("Student fetched successfully!").payload(student).timestamp(Instant.now()).build();
        } else{
            response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Student NOT FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Create new student")
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@RequestBody StudentRequest studentRequest){
        for(Long courseId: studentRequest.getCourses(
        )){
            Course course = courseService.getCourseById(courseId);
            if(course == null){
                ApiResponse<Student> response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("course with given ID NOT FOUND!").payload(null).timestamp(Instant.now()).build();
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }

        Student student = studentService.createStudent(studentRequest);
        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.CREATED.value()).message("Student created successfully!").payload(student).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Update student by ID")
    @PutMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> updateStudentById(@PathVariable("student-id") Long studentId,
                                                                  @RequestBody StudentRequest studentRequest){
        Student student = studentService.getStudentById(studentId);
        if(student == null){
            ApiResponse<Student> response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Student with the given ID NOT FOUND!").payload(null).timestamp(Instant.now()).build();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
        }
        for(Long courseId : studentRequest.getCourses()){
            Course course = courseService.getCourseById(courseId);
            if(course == null){
                ApiResponse<Student> response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Course with the given Id not found").payload(null).timestamp(Instant.now()).build();
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
            }
        }

        Student studentResponse = studentService.updateStudentById(studentId,studentRequest);
        ApiResponse<Student> response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK.value()).message("Student update successfully").payload(studentResponse).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Delete student by ID")
    @DeleteMapping("/{student-id}")
    public ResponseEntity<ApiResponse<Student>> deleteCourseById(@PathVariable("student-id") Long studentId){
        Boolean student = studentService.deleteStudentById(studentId);
        ApiResponse<Student> response;
        if(student){
            response = ApiResponse.<Student>builder().success(true).status(HttpStatus.OK.value()).message("Student deleted successfully!").payload(null).timestamp(Instant.now()).build();
        } else{
            response = ApiResponse.<Student>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Student with the given ID NOT FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}