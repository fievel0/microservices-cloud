package com.tecylab.productApi.mapper;

import com.tecylab.productApi.dto.ProductRequest;
import com.tecylab.productApi.dto.ProductResponse;
import com.tecylab.productApi.model.Product;

public class ProductMapper {

    public static Product toProduct(ProductRequest productRequest) {
        return Product.builder()
                .name(productRequest.name())
                .price(productRequest.price())
                .quantity(productRequest.quantity())
                .status(productRequest.status())
                .build();
    }

    public static ProductResponse toResponse(Product product) {
        return new  ProductResponse(
                product.getId(),
                product.getName(),
                product.getPrice(),
                product.getQuantity(),
                product.getStatus());
    }

}
