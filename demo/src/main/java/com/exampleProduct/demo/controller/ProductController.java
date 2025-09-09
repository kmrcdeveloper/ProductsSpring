package com.exampleProduct.demo.controller;
import com.exampleProduct.demo.dto.ProductDTO;
import com.exampleProduct.demo.exception.BadRequestException;
import com.exampleProduct.demo.repository.Product;
import com.exampleProduct.demo.repository.ProductRepository;
import com.exampleProduct.demo.service.ProductService;
import com.exampleProduct.demo.util.ProductMapper;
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
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    @Autowired
    private ProductService productService;

    // Listar todos los productos
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        log.info("aqui estamos en el servie!!");
        return ResponseEntity.ok(productService.getAllProducts());
    }

    // Crear producto
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody ProductDTO productDTO) {

        return ResponseEntity.ok(productService.createProduct(productDTO));
    }

    // Buscar producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    // Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody ProductDTO productDTO) {
        return ResponseEntity.ok(productService.updateProduct(id, productDTO));
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/cookies")
    public String getOneCokie(@CookieValue(value = "user-token",defaultValue = "desconocido") String token){
        log.info("el valor de la cookie es  {}",token);
        return "El valor del cookie es "+token;
    }

    @GetMapping("/multiHeader")
    public String getMultiHeader(
            @RequestHeader(value = "User-Agent", defaultValue = "es-Pe")String useAgent,
            @RequestHeader(value = "Accept-Languaje", defaultValue = "fr-default") String language
    ){
        log.info("el valor del user Agent es {} y el valor del lenguaje {}",useAgent,language);

        return "El valor del cokie es |" + useAgent + "lenguaje"+ language;
    }

    // Filtrar productos por nombre
    @GetMapping("/filter")
    // filter?name=mouse
    public ResponseEntity<List<ProductDTO>> getFilterByName(@RequestParam("name") String name) {
        return ResponseEntity.ok(productService.getProductFilterByName(name));
    }

    // Obtener precio total
    @GetMapping("/total-price")
    public ResponseEntity<Double> getTotalPrice() {
        return ResponseEntity.ok(productService.getTotalPrice());
    }

    // Producto con mayor precio
    @GetMapping("/max-price")
    public ResponseEntity<ProductDTO> getHighestPriceProduct() {
        Optional<ProductDTO> product = productService.getHighestPriceProduct();
        return product.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
    @GetMapping("/lowest-price")
    public ResponseEntity<ProductDTO> getLowestPriceProduct() {
        Optional<ProductDTO> lowestProduct = productService.getLowestPriceProduct();
        return lowestProduct.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // Obtener un producto específico validando ID
    @GetMapping("/testv1/{id}")
    public ResponseEntity<ProductDTO> getTestv1(@PathVariable Long id) {
        if (id == null || id <= 0) {
            throw new RuntimeException("El id no puede ser vacío o menor a 1");
        }
        return ResponseEntity.ok(productService.getOneProductOnly(id));
    }


}
