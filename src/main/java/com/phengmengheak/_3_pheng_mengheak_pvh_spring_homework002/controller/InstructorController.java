package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.controller;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Instructor;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.InstructorRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.response.ApiResponse;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.InstructorService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;

@RestController
@RequestMapping("api/v1/instructors")
public class InstructorController {
    public final InstructorService instructorService;

    public InstructorController(InstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @Operation(summary = "Gel all instructors")
    @GetMapping
    public ResponseEntity<ApiResponse<List<Instructor>>> getAllInstructors(@RequestParam(defaultValue = "1") Integer page,@RequestParam(defaultValue = "10") Integer size){
        List<Instructor> instructors = instructorService.getAllInstructors(page,size);
        ApiResponse<List<Instructor>> apiResponse = ApiResponse.<List<Instructor>>builder().success(true).status(HttpStatus.OK.value()).message("Instructors fetched successfully!").payload(instructors).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.OK).body(apiResponse);
    }

    @Operation(summary = "Get instructor by ID")
    @GetMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> getInstructorById(@PathVariable("instructor-id") Long instructorId){
        Instructor instructor = instructorService.getInstructorById(instructorId);
        ApiResponse<Instructor> response;
        if(instructor != null){
            response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK.value()).message("Instructor fetched successfully!").payload(instructor).timestamp(Instant.now()).build();
        }else{
            response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Instructor NOT FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(summary = "Create a new instructor")
    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> createInstructor(@RequestBody InstructorRequest instructorRequest){
        Instructor instructor = instructorService.createInstructor(instructorRequest);
        ApiResponse<Instructor> response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.CREATED.value()).message("Instructor created successfully!").payload(instructor).timestamp(Instant.now()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(summary = "Update instructor by ID")
    @PutMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<Instructor>> updateStudentById(@PathVariable("instructor-id")  Long instructorId,
                                                                     @RequestBody InstructorRequest instructorRequest){
        Instructor instructor = instructorService.updateStudentById(instructorId,instructorRequest);
        ApiResponse<Instructor> response;
        if(instructor != null){
            response = ApiResponse.<Instructor>builder().success(true).status(HttpStatus.OK.value()).message("Instructor updated successfully!").payload(instructor).timestamp(Instant.now()).build();
        } else {
            response = ApiResponse.<Instructor>builder().success(false).status(HttpStatus.NOT_FOUND.value()).message("Instructor NOT FOUND!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @Operation(summary = "Delete instructor by ID")
    @DeleteMapping("/{instructor-id}")
    public ResponseEntity<ApiResponse<String>> deleteInstructorById(@PathVariable("instructor-id") Long instructorId){
        Boolean instructor = instructorService.deleteInstructorById(instructorId);
        ApiResponse<String> response;
        if(instructor){
            response = ApiResponse.<String>builder().success(true).status(HttpStatus.OK.value()).message("Instructor deleted successfully!").payload(null).timestamp(Instant.now()).build();
        } else{
            response = ApiResponse.<String>builder().success(true).status(HttpStatus.NOT_FOUND.value()).message("No instructors found with the given ID!").payload(null).timestamp(Instant.now()).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(response);
    }
}
