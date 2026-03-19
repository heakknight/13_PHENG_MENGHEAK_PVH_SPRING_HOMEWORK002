package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.impl;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.CourseRequest;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.CourseRepository;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service.CourseService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;

    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public List<Course> getAllCourses(Integer page, Integer size) {
        Integer offset = (page - 1 ) * size;
        return courseRepository.getAllCourses(offset,size);
    }

    @Override
    public Course getCourseById(Long courseId) {
        return courseRepository.getCourseById(courseId);
    }

    @Override
    public Course createCourse(CourseRequest courseRequest) {
        return courseRepository.createCourse(courseRequest);
    }

    @Override
    public Course updateCourseById(Long courseId, CourseRequest courseRequest) {
        return courseRepository.updateCourseById(courseId,courseRequest);
    }

    @Override
    public Boolean deleteCourseById(Long courseId) {
        return courseRepository.deleteCourseById(courseId);
    }
}
