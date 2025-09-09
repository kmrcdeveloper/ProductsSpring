package com.exampleProduct.demo.util;

import com.exampleProduct.demo.dto.ProductDTO;
import com.exampleProduct.demo.repository.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    // Convierte Product → ProductDTO
    ProductDTO productToProductDTO(Product product);

    // Convierte ProductDTO → Product
    Product productDTOtoProduct(ProductDTO productDTO);

    // Convierte lista de Product → lista de ProductDTO
    List<ProductDTO> productsToProductDTOs(List<Product> products);

    // Convierte lista de ProductDTO → lista de Product
    List<Product> productDTOsToProducts(List<ProductDTO> productDTOs);
}
