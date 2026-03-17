package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Instructor;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.InstructorRequest;

import java.util.List;

public interface InstructorService {

    List<Instructor> getAllIInstructors(Integer page, Integer size);

    Instructor getInstructorById(Long instructorId);

    Instructor createInstructor(InstructorRequest instructorRequest);

    Instructor updateStudentById(Long instructorId, InstructorRequest instructorRequest);

    Boolean deleteInstructorById(Long instructorId);
}
