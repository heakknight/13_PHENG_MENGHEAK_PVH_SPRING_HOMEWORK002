package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.impl;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Instructor;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.InstructorRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.InstructorRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.InstructorService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;

    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    @Override
    public List<Instructor> getAllIInstructors(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return instructorRepository.getAllInstructors(offset, size);
    }

    @Override
    public Instructor getInstructorById(Long instructorId) {
        return instructorRepository.getInstructorById(instructorId);
    }

    @Override
    public Instructor createInstructor(InstructorRequest instructorRequest) {
        return instructorRepository.createInstructor(instructorRequest);
    }

    @Override
    public Instructor updateStudentById(Long instructorId, InstructorRequest instructorRequest) {
        return instructorRepository.updateStudentById(instructorId,instructorRequest);
    }

    @Override
    public Boolean deleteInstructorById(Long instructorId) {
        return instructorRepository.deleteInstructorById(instructorId);
    }
}