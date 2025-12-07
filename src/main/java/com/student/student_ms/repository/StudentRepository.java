package com.student.student_ms.repository;

import com.student.student_ms.UserNotFoundException;
import com.student.student_ms.dto.req.StudentRequestDto;
import com.student.student_ms.dto.res.StudentResponseDto;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentRepository {
    private List<StudentResponseDto> students = new ArrayList<>();


    public List<StudentResponseDto> allStudents() {
        return students;
    }

    public StudentResponseDto getStudentByName(String name) {
        for (StudentResponseDto student: students) {
            if (student.name().equalsIgnoreCase(name)) {
                return  student;
            }
        }
        return null;
    }

    public StudentResponseDto updateStudent(String name , StudentRequestDto studentRequestDto) {
        StudentResponseDto studentResponseDto = getStudentByName(name);
        if (studentResponseDto == null) {
            throw new UserNotFoundException("User not found");
        }
        students.remove(studentResponseDto);
        StudentResponseDto newStudent = StudentResponseDto.builder()
                .name(studentRequestDto.name())
                .email(studentRequestDto.email())
                .phone(studentRequestDto.phone())
                .build();
        students.add(newStudent);
        return newStudent;
    }


    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        StudentResponseDto student = StudentResponseDto.builder()
                .name(studentRequestDto.name())
                .email(studentRequestDto.email())
                .phone(studentRequestDto.phone())
                .build();
        students.add(student);
        return student;
    }

    public void deleteUserByName(String name) {
            StudentResponseDto studentResponseDto = getStudentByName(name);
            students.remove(studentResponseDto);
    }
}
