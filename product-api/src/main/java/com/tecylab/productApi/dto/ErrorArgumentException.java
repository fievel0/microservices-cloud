package com.tecylab.productApi.dto;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorArgumentException (

    LocalDateTime timestamp,
    Integer status,
    String errorCode,
    Map<String, String> message

) { }