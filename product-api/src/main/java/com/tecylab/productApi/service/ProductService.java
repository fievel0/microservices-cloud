package com.tecylab.productApi.service;

import com.tecylab.productApi.dto.ProductRequest;
import com.tecylab.productApi.dto.ProductResponse;
import com.tecylab.productApi.model.Product;

import java.util.List;

public interface ProductService {

    List<ProductResponse> findAll();
    ProductResponse findById(Long id);
    List<ProductResponse> findProductsByIdList(List<Long> ids);
    ProductResponse createProduct(ProductRequest productRequest);
    ProductResponse updateProduct(Long id, ProductRequest productRequest);
    void deleteById(Long id);

}
