package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface StudentCourseRepository {

    @Results(id = "studentCourseMapper", value = {
            @Result(property = "courseId", column = "course_id"),
            @Result(property = "courseName", column = "course_name"),
            @Result(property = "description", column = "description"),
            @Result(property = "instructor", column = "instructor_id",
                    one = @One(select = "com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.InstructorRepository.getInstructorById"))
    })
    @Select("""
        SELECT c.* FROM courses c
        INNER JOIN student_course sc ON c.course_id = sc.course_id
        WHERE sc.student_id = #{studentId}
    """)
    List<Course> getCoursesByStudentId(Long studentId);

    @Insert("""
        INSERT INTO student_course
        VALUES (#{studentId}, #{courseId})
    """)
    void insertStudentCourse(@Param("studentId") Long studentId, @Param("courseId") Long courseId);

    @Delete("""
        DELETE FROM student_course WHERE student_id = #{studentId}
    """)
    void deleteStudentCourseByStudentId(Long studentId);
}