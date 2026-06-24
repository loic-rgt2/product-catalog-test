package com.test.backend.module.product.mapper;

import com.test.backend.module.product.domain.dto.ProductDTO;
import com.test.backend.module.product.domain.entity.Product;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDTO productToProductDTO(Product product);

    List<ProductDTO> productsToProductsDTO(List<Product> productList);
}
