package com.test.backend.module.product.service;

import com.test.backend.module.product.domain.dto.ProductDTO;
import com.test.backend.module.product.mapper.ProductMapper;
import com.test.backend.module.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private static final int TOP_LIMIT = 5;

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    public List<ProductDTO> findAll() {
        return productMapper.productsToProductsDTO(productRepository.findAll());
    }

    public long countAll() {
        return productRepository.count();
    }

    public List<ProductDTO> findMostAppreciatedProducts() {
        return productMapper.productsToProductsDTO(
                productRepository.findMostAppreciatedProducts(PageRequest.of(0, TOP_LIMIT)));
    }

    public List<ProductDTO> findLowestRatedProducts() {
        return productMapper.productsToProductsDTO(
                productRepository.findLowestRatedProducts(PageRequest.of(0, TOP_LIMIT)));
    }
}
