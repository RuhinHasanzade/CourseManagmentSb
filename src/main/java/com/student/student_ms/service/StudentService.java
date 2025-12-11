package com.student.student_ms.service;

import com.student.student_ms.dto.req.StudentRequestDto;
import com.student.student_ms.dto.res.StudentResponseDto;
import com.student.student_ms.entity.Student;

import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();

    StudentResponseDto createStudent(StudentRequestDto studentRequestDto);

    StudentResponseDto updateStudent(String name , StudentRequestDto studentRequestDto);

    void deleteStudentByName(String name);
}
