package com.example.demo.repository;

import com.example.demo.Model.product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<product,Long>
{

    @Query("SELECT p FROM product p WHERE " +
                "LOWER(p.productName) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
                "LOWER(p.seller) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
                "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%'))"
        )
       List<product> Searchproducts(String keyword);

   // Optional<product> findByName(String productId);
}




