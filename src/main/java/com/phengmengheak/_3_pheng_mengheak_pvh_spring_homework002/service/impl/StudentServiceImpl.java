package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.impl;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.StudentRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.StudentCourseRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.StudentRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentCourseRepository studentCourseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, StudentCourseRepository studentCourseRepository) {
        this.studentRepository = studentRepository;
        this.studentCourseRepository = studentCourseRepository;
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

    @Override
    public Student createStudent(StudentRequest studentRequest) {
        Student student = studentRepository.createStudent(studentRequest);
        for(Long courseId : studentRequest.getCourses()){
            studentCourseRepository.insertStudentCourse(student.getStudentId(),courseId);
        }
        return studentRepository.getStudentById(student.getStudentId());
    }

    @Override
    public Student updateStudentById(Long studentId, StudentRequest studentRequest) {
        studentRepository.updateStudentById(studentId,studentRequest);
        studentCourseRepository.deleteStudentCourseByStudentId(studentId);

        for(Long courseId : studentRequest.getCourses()){
            studentCourseRepository.insertStudentCourse(studentId,courseId);
        }
        return studentRepository.getStudentById(studentId);
    }

    @Override
    public Boolean deleteStudentById(Long studentId) {
        studentCourseRepository.deleteStudentCourseByStudentId(studentId);
        return studentRepository.deleteStudentById(studentId);
    }
}