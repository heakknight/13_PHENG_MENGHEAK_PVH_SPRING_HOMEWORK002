package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents(Integer page, Integer size);

    Student getStudentById(Long studentId);
}
