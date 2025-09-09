package com.exampleProduct.demo.service;

import com.exampleProduct.demo.dto.ProductDTO;
import com.exampleProduct.demo.exception.ResourceNotFoundException;
import com.exampleProduct.demo.repository.Product;
import com.exampleProduct.demo.repository.ProductRepository;
import com.exampleProduct.demo.util.ProductMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;
import com.exampleProduct.demo.dto.ProductDTO;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController

@Service
@RequiredArgsConstructor
public class ProductService {


    Logger log = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private ProductMapper productMapper;


    @PostConstruct
    private void initializeDatabase() {
        if (productRepository.count() == 0) {
            var products = List.of(
                    new Product(null, "Laptop", 1200.00),
                    new Product(null, "Mouse", 25.50),
                    new Product(null, "Keyboard", 75.00),
                    new Product(null, "Monitor", 300.00),
                    new Product(null, "Webcam", 85.00)
            );

            productRepository.saveAll(products);
            log.info("Productos iniciales insertados.");
        }
    }

    // Crear producto
    public ProductDTO createProduct(ProductDTO productDTO) {
        Product product = productMapper.productDTOtoProduct(productDTO);
        Product savedProduct = productRepository.save(product);
        log.info("Producto creado con éxito: {}", savedProduct);

        return productMapper.productToProductDTO(savedProduct);
    }

    // Listar todos los productos
    public List<ProductDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        log.info("Productos encontrados: {}", products.size());

        return productMapper.productsToProductDTOs(productRepository.findAll());
    }

    // Buscar producto por ID
    public ProductDTO getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con id " + id + " no encontrado"));
        log.info("Producto encontrado: {}", product);
        return productMapper.productToProductDTO(product);
    }

    // Actualizar producto
    public ProductDTO updateProduct(Long id, ProductDTO productDTO) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con id " + id + " no encontrado"));

        existingProduct.setName(productDTO.getName());
        existingProduct.setPrice(productDTO.getPrice());

        Product updatedProduct = productRepository.save(existingProduct);
        log.info("Producto actualizado: {}", updatedProduct);

        return productMapper.productToProductDTO(updatedProduct);
    }

    // Eliminar producto
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Producto con id " + id + " no encontrado");
        }
        productRepository.deleteById(id);
        log.info("Producto eliminado con éxito");

    }




    // Filtrar productos por nombre
    public List<ProductDTO> getProductFilterByName(String name) {
        List<Product> products = productRepository.findByNameContainingIgnoreCase(name);
        log.info("Productos filtrados encontrados: {}", products.size());

        return productMapper.productsToProductDTOs(productRepository.findByNameContainingIgnoreCase(name));
    }

    // Obtener el precio total
    // /total-price
    public Double getTotalPrice() {
        Double totalPrice = productRepository.getTotalPrice();
        log.info(" Precio total calculado: {}", totalPrice);

        return productRepository.getTotalPrice();
    }

    // Obtener producto más caro
    // /max-price
    public Optional<ProductDTO> getHighestPriceProduct() {
        Optional<Product> product = productRepository.findHighestPriceProduct();
        if (product.isPresent()) {
            log.info("Producto más caro encontrado: {}", product.get());
        } else {
            log.warn("No hay productos en la base de datos");
        }
        return productRepository.findHighestPriceProduct().map(productMapper::productToProductDTO);
    }

    // Obtener producto más barato
    // /lowest-price
    public Optional<ProductDTO> getLowestPriceProduct() {
        Optional<Product> product = productRepository.findLowestPriceProduct();

        log.info("Producto más barato encontrado: {}", product.get());

        return productRepository.findLowestPriceProduct().map(productMapper::productToProductDTO);
    }

    // Obtener un producto específico validando si existe
    //products/testv1/{id}
    public ProductDTO getOneProductOnly(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto con id " + id + " no encontrado"));

        log.info("Producto obtenido correctamente: {}", product);

        return productMapper.productToProductDTO(product);
    }



}
