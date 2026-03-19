package com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.request;

import com.phengmengheak._3_pheng_mengheak_pvh_spring_homework002.model.entity.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentRequest {
    private String student_name;
    private String email;
    private String phone_number;
    private List<Course> courses;
}
