package com.student.student_ms.entity;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@ToString
@Table(name = "students")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private String password;
    private String phone;
}
