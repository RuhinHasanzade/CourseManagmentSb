package com.student.student_ms.service.impl;

import com.student.student_ms.UserNotFoundException;
import com.student.student_ms.dto.req.StudentRequestDto;
import com.student.student_ms.dto.res.StudentResponseDto;
import com.student.student_ms.entity.Student;
import com.student.student_ms.repository.StudentRepository;
import com.student.student_ms.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public List<Student> getAllStudents() {

        return studentRepository.findAll();
//        List<StudentResponseDto> studentResponseDtoList = new ArrayList<>();
//        List<Student> students = studentRepository.findAll();
//        for (Student student1 : students) {
//           StudentResponseDto dto =   StudentResponseDto.builder()
//                    .id(student1.getId())
//                   .name(student1.getName())
//                   .email(student1.getEmail())
//                   .phone(student1.getPhone())
//                   .build();
//           studentResponseDtoList.add(dto);
//        }
//        return studentResponseDtoList;
    }

    @Override
    public StudentResponseDto createStudent(StudentRequestDto studentRequestDto) {
       Student student = Student.builder()
               .phone(studentRequestDto.phone())
               .name(studentRequestDto.name())
               .email(studentRequestDto.email())
               .password(studentRequestDto.password())
               .build();
       studentRepository.save(student);

       return  StudentResponseDto.builder()
               .id(student.getId())
               .name(studentRequestDto.name())
               .phone(studentRequestDto.phone())
               .email(studentRequestDto.email())
               .build();
    }

    @Override
    public Student updateStudent(Long id, StudentRequestDto studentRequestDto) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found"));
        student.setName(studentRequestDto.name());
        student.setEmail(studentRequestDto.email());
        student.setPassword(studentRequestDto.password());
        student.setPhone(studentRequestDto.phone());
        studentRepository.save(student);
        return student;
    }


    @Override
    public void deleteStudentByName(String name) {
        Student student  = studentRepository.findByName(name).orElseThrow(()-> new UserNotFoundException("User not found" + name));
        studentRepository.delete(student);
    }
}
