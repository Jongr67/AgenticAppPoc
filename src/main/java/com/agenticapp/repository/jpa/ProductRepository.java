package com.agenticapp.repository.jpa;

import com.agenticapp.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    /**
     * Find products by category
     */
    List<Product> findByCategoryIgnoreCase(String category);
    
    /**
     * Find products by price range
     */
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN :minPrice AND :maxPrice")
    List<Product> findByPriceRange(@Param("minPrice") BigDecimal minPrice, @Param("maxPrice") BigDecimal maxPrice);
    
    /**
     * Find products by brand
     */
    List<Product> findByBrandIgnoreCase(String brand);
    
    /**
     * Find products with low stock
     */
    @Query("SELECT p FROM Product p WHERE p.stockQuantity <= p.reorderLevel")
    List<Product> findLowStockProducts();
    
    /**
     * Find products by name containing text
     */
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Product> findByNameContainingIgnoreCase(@Param("searchTerm") String searchTerm);
    
    /**
     * Find products by status
     */
    List<Product> findByStatus(String status);
    
    /**
     * Find products by SKU
     */
    Product findBySku(String sku);
    
    /**
     * Get average price by category
     */
    @Query("SELECT AVG(p.price) FROM Product p WHERE p.category = :category")
    BigDecimal getAveragePriceByCategory(@Param("category") String category);
    
    /**
     * Find most expensive products
     */
    @Query("SELECT p FROM Product p ORDER BY p.price DESC")
    List<Product> findMostExpensiveProducts();
    
    /**
     * Find products by description containing text
     */
    @Query("SELECT p FROM Product p WHERE LOWER(p.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Product> findByDescriptionContainingIgnoreCase(@Param("searchTerm") String searchTerm);
}

