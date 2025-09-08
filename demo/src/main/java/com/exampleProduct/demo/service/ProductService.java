package com.exampleProduct.demo.service;

import com.exampleProduct.demo.repository.Product;
import com.exampleProduct.demo.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@RestController


public class ProductService {


    Logger log = LoggerFactory.getLogger(ProductService.class);

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        // Inicializar la base de datos con los datos de ejemplo
        initializeDatabase();
    }

    // Método para agregar los productos si la base de datos está vacía
    private void initializeDatabase() {
        if (productRepository.count() == 0) {
            productRepository.saveAll(List.of(
                    new Product(null, "Laptop", 1200.00),
                    new Product(null, "Mouse", 25.50),
                    new Product(null, "Keyboard", 75.00),
                    new Product(null, "Monitor", 300.00),
                    new Product(null, "Webcam", 85.00)
            ));
        }
    }


    public List<Product> getAllProducts(){
        log.info("aqui estamos en el servies!!");
        List<Product> resultProduct =productRepository.findAll();
        return resultProduct ;
    }
    public Optional<Product> getProductById(Long id) {
        return productRepository.findById(id);
    }


    public Product saveProduct(Product p) {
        log.info("Aqui se guarda un producto saveOneV2" + p);
        return this.productRepository.save(p);
    }


    public Product updateOneProduct(Long id, Product p) {
        Product Product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no se encuentra " + id));
        Product.setName(p.getName());
        Product.setPrice(p.getPrice());

        return this.productRepository.save(Product);
    }

    public void deleteOneProduct(Long id) {
        this.productRepository.deleteById(id);
    }
    private List<Product> products = new ArrayList<>();


    public double getTotalPrice() {
        return productRepository.findAll().stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public Optional<Product> getHighestPriceProduct() {
        return Optional.ofNullable(productRepository.findFirstByOrderByPriceDesc());
    }

    public Product getLowestPriceProduct() {
        return productRepository.findFirstByOrderByPriceAsc();
    }

    public List<Product> findByPriceRange(double minPrice, double maxPrice) {
        return productRepository.findByPriceBetween(minPrice, maxPrice);
    }


}
