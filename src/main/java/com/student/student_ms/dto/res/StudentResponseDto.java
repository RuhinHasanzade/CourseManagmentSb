package com.student.student_ms.dto.res;

import lombok.*;


@Builder
public record StudentResponseDto(
        Long id,
        String name,
        String email,
        String phone,
        String password
        ) {

}
