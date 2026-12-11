package com.tecylab.productApi.dto;

import com.tecylab.productApi.model.Status;

import java.math.BigDecimal;

public record ProductResponse(

        Long id,
        String name,
        BigDecimal price,
        Integer quantity,
        Status status

) {
}
