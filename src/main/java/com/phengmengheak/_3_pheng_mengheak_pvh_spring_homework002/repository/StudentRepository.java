package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Student;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.StudentRequest;
import org.apache.ibatis.annotations.*;
import org.springframework.web.service.annotation.DeleteExchange;

import java.util.List;

@Mapper
public interface StudentRepository {

    @Results(id = "studentMapping",value = {
      @Result(property = "studentId", column = "student_id"),
      @Result(property = "studentName", column = "student_name"),
      @Result(property = "phoneNumber",column = "phone_number"),
            @Result(property = "courses", column = "student_id", javaType = java.util.List.class,
                    many = @Many(select = "com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.StudentCourseRepository.getCoursesByStudentId"))
    })

    @Select("""
        SELECT * FROM students OFFSET #{offset} LIMIT #{size}
    """)
    List<Student> getAllStudents(Integer offset, Integer size);

    @ResultMap("studentMapping")
    @Select("""
        SELECT * FROM students WHERE student_id = #{studentId}
    """)
    Student getStudentById(Long studentId);

    @ResultMap("studentMapping")
    @Select("""
        INSERT INTO students VALUES (DEFAULT,#{req.studentName},#{req.email},#{req.phoneNumber}) RETURNING *
    """)
    Student createStudent(@Param("req") StudentRequest studentRequest);

    @ResultMap("studentMapping")
    @Select("""
      UPDATE students SET student_name = #{req.studentName},
                            email = #{req.email},
                            phone_number = #{req.phoneNumber}  WHERE student_id = #{studentId} RETURNING *;
    """)
    void updateStudentById(Long studentId,@Param("req") StudentRequest studentRequest);

    @ResultMap("studentMapping")
    @Delete("""
        DELETE FROM students WHERE student_id = #{studentId}
    """)
    Boolean deleteStudentById(Long studentId);
}
