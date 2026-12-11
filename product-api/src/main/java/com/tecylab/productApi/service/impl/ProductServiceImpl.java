package com.tecylab.productApi.service.impl;

import com.tecylab.productApi.annotation.LogOperation;
import com.tecylab.productApi.dto.ProductRequest;
import com.tecylab.productApi.dto.ProductResponse;
import com.tecylab.productApi.exception.ProductNotFoundException;
import com.tecylab.productApi.mapper.ProductMapper;
import com.tecylab.productApi.model.OperationLog;
import com.tecylab.productApi.model.Product;
import com.tecylab.productApi.repository.OperationLogRepository;
import com.tecylab.productApi.repository.ProductRepository;
import com.tecylab.productApi.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Override
    @Cacheable(value = "products", key = "'allProducts'")
    @LogOperation(description = "Retrieve all products", operationType = LogOperation.OperationType.READ)
    public List<ProductResponse> findAll() {
        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Cacheable(value = "products", key = "#id")
    @LogOperation(
            description = "Retrieve product by ID: #id, and quantity: #quantity",
            operationType = LogOperation.OperationType.READ
    )
    public ProductResponse findById(Long id) {
        return productRepository.findById(id)
                .map(ProductMapper::toResponse)
                .orElseThrow(()-> new ProductNotFoundException("Product not found with id: " + id));
    }

    @Override
    public List<ProductResponse> findProductsByIdList(List<Long> ids) {

        Map<Long, Product> productsById = productRepository.findProductsByIdList(ids)
                .stream()
                .collect(Collectors.toMap(
                        Product::getId,
                        product -> product
                ));

        return ids.stream()
                .map(id -> {
                    Product product = productsById.get(id);

                    return product != null
                            ? ProductMapper.toResponse(product)
                            : new ProductResponse(
                            id,
                            null,
                            null,
                            null,
                            null
                    );
                })
                .toList();
    }

    @Override
    @CacheEvict(value = "products", key = "'allProducts'")
    @LogOperation(
            description = "Producto creado con id=#resultID",
            operationType = LogOperation.OperationType.CREATE)
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = ProductMapper.toProduct(productRequest);
        Product productCreated = productRepository.save(product);
        return ProductMapper.toResponse(productCreated);
        //return ProductMapper.toResponse(productRepository.save(ProductMapper.toProduct(productRequest)));
    }

    @Override
    @CacheEvict(
            value = "products",
            key = "#id"
    )
    @LogOperation(description = "Producto actualizado con id=#id", operationType = LogOperation.OperationType.UPDATE)
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product productToUpdate = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found with id: " + id));

        productToUpdate.setName(productRequest.name());
        productToUpdate.setPrice(productRequest.price());
        productToUpdate.setQuantity(productRequest.quantity());
        productToUpdate.setStatus(productRequest.status());

        Product updatedProduct = productRepository.save(productToUpdate);

        return ProductMapper.toResponse(updatedProduct);
    }

    @Override
    @CacheEvict(
            value = "products",
            allEntries = true
    )
    @LogOperation(description = "Producto eliminado con id=#id", operationType = LogOperation.OperationType.DELETE)
    public void deleteById(Long id) {
        Product productToDelete = productRepository.findById(id)
                .orElseThrow(()-> new ProductNotFoundException("Product not found with id: " + id));
        productRepository.deleteById(id);
    }
}