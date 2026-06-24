package com.test.backend.module.product.repository;

import com.test.backend.module.product.domain.entity.Product;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("""
            SELECT p
            FROM Product p
            JOIN p.reviews r
            WHERE r.notation > 3
            GROUP BY p
            ORDER BY COUNT(r) DESC
            """)
    List<Product> findMostAppreciatedProducts(Pageable pageable);

    @Query("""
            SELECT p
            FROM Product p
            JOIN p.reviews r
            GROUP BY p
            HAVING AVG(r.notation) < 3
            ORDER BY AVG(r.notation) ASC
            """)
    List<Product> findLowestRatedProducts(Pageable pageable);
}
