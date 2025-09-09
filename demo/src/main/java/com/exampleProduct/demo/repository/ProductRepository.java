package com.exampleProduct.demo.repository;

import com.exampleProduct.demo.dto.ProductDTO;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {

    // Filtrar productos por nombre (insensible a mayúsculas)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Obtener el producto con el precio máximo
    @Query("SELECT p FROM Product p WHERE p.price = (SELECT MAX(p2.price) FROM Product p2)")
    Optional<Product> findHighestPriceProduct();

    // Producto con menor precio
    @Query("SELECT p FROM Product p ORDER BY p.price ASC LIMIT 1")
    Optional<Product> findLowestPriceProduct();

    // Obtener el precio total de todos los productos
    @Query("SELECT SUM(p.price) FROM Product p")
    Double getTotalPrice();

    //JPQL
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%',:name,'%'))")
    List<Product> searchbyname(@Param("name") String name);

}
