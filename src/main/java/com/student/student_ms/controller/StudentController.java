package com.student.student_ms.controller;

import com.student.student_ms.dto.req.StudentRequestDto;
import com.student.student_ms.dto.res.StudentResponseDto;
import com.student.student_ms.entity.Student;
import com.student.student_ms.repository.StudentRepository;
import com.student.student_ms.service.StudentService;
import com.student.student_ms.service.impl.StudentServiceImpl;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    @PostMapping()
    public ResponseEntity<StudentResponseDto> createUser(@RequestBody  StudentRequestDto studentRequestDto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(studentService.createStudent(studentRequestDto));
    }

    @DeleteMapping("/{name}")
    public ResponseEntity<StudentResponseDto> deleteUser(@PathVariable String name) {
        studentService.deleteStudentByName(name);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{name}")
    public ResponseEntity<StudentResponseDto> updateUser(  @PathVariable String name,@RequestBody StudentRequestDto studentRequestDto) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(studentService.updateStudent(name,studentRequestDto));
    }

}