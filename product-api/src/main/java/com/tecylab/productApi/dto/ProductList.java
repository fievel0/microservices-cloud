package com.tecylab.productApi.dto;

import com.tecylab.productApi.model.Product;

import java.util.List;

public record ProductList(

        List<Long> productList

) {
}
