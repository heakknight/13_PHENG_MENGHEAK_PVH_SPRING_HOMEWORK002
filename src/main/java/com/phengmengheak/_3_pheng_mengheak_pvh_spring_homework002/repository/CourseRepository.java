package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.CourseRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface CourseRepository {

    @Results(id = "courseMapper", value = {
        @Result(property = "courseId", column = "course_id"),
        @Result(property = "courseName", column = "course_name"),
        @Result(property = "instructor",column = "instructor_id", one = @One(select = "com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository.InstructorRepository.getInstructorById"))
    })
    @Select("SELECT * FROM courses OFFSET #{offset} LIMIT #{size}")
    List<Course> getAllCourses(Integer offset, Integer size);

    @Select("""
        SELECT * FROM courses WHERE course_id = #{courseId}
    """)
    @ResultMap("courseMapper")
    Course getCourseById(Long courseId);

    @Select("""
        INSERT INTO courses VALUES (DEFAULT, #{req.courseName}, #{req.description}, #{req.instructorId}) RETURNING *
    """)
    @ResultMap("courseMapper")
    Course createCourse(@Param("req") CourseRequest courseRequest);

    @Select("""
        UPDATE courses SET course_name = #{req.courseName}, description = #{req.description}, instructor_id = #{req.instructorId} WHERE course_id = #{courseId}
    """)
    @ResultMap("courseMapper")
    Course updateCourseById(Long courseId,@Param("req") CourseRequest courseRequest);

    @Delete("""
        DELETE FROM courses where course_id = #{courseId};
    """)
    Boolean deleteCourseById(Long courseId);

    @Select("""
        SELECT c.* FROM courses c 
        JOIN student_course sc ON c.course_id = sc.course_id 
        WHERE sc.student_id = #{studentId}
    """)
    @ResultMap("courseMapper")
    List<Course> getCoursesByStudentId(Long studentId);
}
