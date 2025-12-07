package com.student.student_ms.dto.res;

import lombok.*;


@Builder
public record StudentResponseDto(
        String name,
        String email,
        String phone
        ) {

}
