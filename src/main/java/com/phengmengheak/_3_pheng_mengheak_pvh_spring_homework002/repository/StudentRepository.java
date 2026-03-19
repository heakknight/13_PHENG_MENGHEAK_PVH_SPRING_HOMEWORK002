package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapping",value = {
      @Result(property = "studentId", column = "student_id"),
      @Result(property = "studentName", column = "student_name"),
      @Result(property = "phoneNumber",column = "phone_number"),
      @Result(property = "courses",column = "course_id", many = @Many(select = "com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.CourseRepository.getCourseById"))
    })

    @Select("""
        SELECT * FROM students OFFSET #{offset} LIMIT #{size}
    """)
    List<Student> getAllStudents(Integer offset, Integer size);

    @Select("""
        SELECT * FROM students WHERE student_id = #{studentId}
    """)
    @ResultMap("studentMapping")
    Student getStudentById(Long studentId);
}
