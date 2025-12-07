package com.student.student_ms.service.impl;

import com.student.student_ms.UserNotFoundException;
import com.student.student_ms.dto.req.StudentRequestDto;
import com.student.student_ms.dto.res.StudentResponseDto;
import com.student.student_ms.repository.StudentRepository;
import com.student.student_ms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<StudentResponseDto> getAllStudents() {
        return studentRepository.allStudents();
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
        var resp = studentRepository.createStudent(studentRequestDto);
        return resp;
    }

    @Override
    public StudentResponseDto updateStudent(String name , StudentRequestDto studentRequestDto) {
        return studentRepository.updateStudent( name,studentRequestDto);
    }


    @Override
    public void deleteStudentByName(String name) {
        studentRepository.deleteUserByName(name);
    }
}
