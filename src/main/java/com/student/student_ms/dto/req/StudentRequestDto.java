package com.student.student_ms.dto.req;

public record StudentRequestDto(
        String email,
        String name,
        String phone,
        String password
) {
}
