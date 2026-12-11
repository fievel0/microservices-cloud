package com.tecylab.productApi.dto;

import java.time.LocalDateTime;

public record ErrorDTO (

        LocalDateTime timestamp,
        Integer status,
        String errorCode,
        String message

) {
}
