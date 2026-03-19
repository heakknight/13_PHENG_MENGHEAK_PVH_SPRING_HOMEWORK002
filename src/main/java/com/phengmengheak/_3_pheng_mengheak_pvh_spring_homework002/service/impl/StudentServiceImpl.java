package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.impl;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.StudentRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> getAllStudents(Integer page, Integer size) {
        Integer offset = (page - 1) * size;
        return studentRepository.getAllStudents(offset,size);
    }

    @Override
    public Student getStudentById(Long studentId) {
        return studentRepository.getStudentById(studentId);
    }
}
