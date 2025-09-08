package com.exampleProduct.demo.controller;
import com.exampleProduct.demo.repository.Product;
import com.exampleProduct.demo.repository.ProductRepository;
import com.exampleProduct.demo.service.ProductService;
import com.github.javafaker.Faker;
import lombok.RequiredArgsConstructor;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {


    Logger log = LoggerFactory.getLogger(ProductController.class);

    private final Faker faker=new Faker (new Locale("es"));
    private final Random random = new Random();

    @Autowired
    private ProductService productService;

    @GetMapping
    public List<Product> getAllProduct(){
        log.info("aqui estamos en el servie!!");
        return productService.getAllProducts() ;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Product>> getProductById(@PathVariable Long id) {
        Optional<Product> product = productService.getProductById(id);
        if (product.isPresent()) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public Product create(@RequestBody Product p){
        return this.productService.saveProduct(p);
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable long id, @RequestBody Product p) {
        return this.productService.updateOneProduct(id, p);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        this.productService.deleteOneProduct(id);
    }

    //new
    @GetMapping("/total-price")
    public ResponseEntity<Double> getTotalPrice() {
        double totalPrice = productService.getTotalPrice();
        return ResponseEntity.ok(totalPrice);
    }

    @GetMapping("/max-price")
    public ResponseEntity<Product> getHighestPriceProduct() {
        Optional<Product> product = productService.getHighestPriceProduct();

        return product.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/lowest-price")
    public ResponseEntity<Product> getLowestPriceProduct() {
        Product lowestPriceProduct = productService.getLowestPriceProduct();
        if (lowestPriceProduct != null) {
            return ResponseEntity.ok(lowestPriceProduct);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    //http://localhost:8085/products/by-price-range?minPrice=50&maxPrice=150
    @GetMapping("/by-price-range")
    public ResponseEntity<List<Product>> getProductsByPriceRange(
            @RequestParam(name = "minPrice") double minPrice,
            @RequestParam(name = "maxPrice") double maxPrice) {

        List<Product> products = productService.findByPriceRange(minPrice, maxPrice);
        if (!products.isEmpty()) {
            return ResponseEntity.ok(products);
        } else {
            return ResponseEntity.noContent().build();
        }
    }


}
