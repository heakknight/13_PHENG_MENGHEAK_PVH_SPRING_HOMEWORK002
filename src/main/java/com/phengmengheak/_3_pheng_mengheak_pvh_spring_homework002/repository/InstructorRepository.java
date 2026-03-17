package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.repository;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Instructor;
import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request.InstructorRequest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface InstructorRepository {

    @Results(id = "instructorMapper", value = {
            @Result(property = "instructorId",column = "instructor_id"),
            @Result(property = "instructorName",column = "instructor_name")
    })
    @Select("""
        SELECT * FROM instructors OFFSET #{offset} LIMIT #{size}
    """)
    List<Instructor> getAllInstructors(Integer offset, Integer size);

    @Select("""
        SELECT * FROM instructors WHERE instructor_id = #{instructorId};
    """)
    @ResultMap("instructorMapper")
    Instructor getInstructorById(Long instructorId);

    @Select("""
        INSERT INTO instructors VALUES(DEFAULT, #{req.instructorName},#{req.email}) RETURNING *
    """)
    @ResultMap("instructorMapper")
    Instructor createInstructor(@Param("req") InstructorRequest instructorRequest);

    @Select("""
        UPDATE instructors SET instructor_name = #{req.instructorName}, email = #{req.email} WHERE instructor_id = #{instructorId} RETURNING *
    """)
    @ResultMap("instructorMapper")
    Instructor updateStudentById(Long instructorId,@Param("req") InstructorRequest instructorRequest);

    @Delete("""
        DELETE FROM instructors WHERE instructor_id = #{instructorId};
    """)
    Boolean deleteInstructorById(Long instructorId);
}
