package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.controller;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.response.ApiResponse;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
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

//    @Operation(summary = "Create new student")
//    @PostMapping
//    public Re
}