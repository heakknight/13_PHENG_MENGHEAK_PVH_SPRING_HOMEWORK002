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
    private String studentName;
    private String email;
    private String phoneNumber;
    private List<Long> courses;
}
