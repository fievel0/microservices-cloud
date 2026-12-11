package com.tecylab.productApi.dto;

import com.tecylab.productApi.model.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ProductRequest(

        @NotBlank(message = "Name is required")
        @Schema(description = "The name of the product", example = "Manzanas")
        String name,

        @Positive(message = "Price must be a positive value")
        @Schema(description = "The price of the product", example = "5")
        BigDecimal price,

        @Min(value = 0, message = "Quantity must be a non-negative value")
        @Schema(description = "The quantity of the product", example = "10")
        Integer quantity,

        @NotNull(message = "Status is required")
        @Schema(description = "The status of the product", example = "ACTIVE")
        Status status

) {
}
