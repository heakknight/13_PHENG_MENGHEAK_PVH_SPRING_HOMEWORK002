package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.service;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.CourseRequest;

import java.util.List;

public interface CourseService {
    List<Course> getAllCourses(Integer page, Integer size);

    Course getCourseById(Long courseId);

    Course createCourse(CourseRequest courseRequest);

    Course updateCourseById(Long courseId, CourseRequest courseRequest);

    Boolean deleteCourseById(Long courseId);
}
