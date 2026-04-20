package com.example.demo.repository;

import com.example.demo.Model.Cart;
import com.example.demo.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartRepository extends JpaRepository<Cart,Long>
{
   // Cart findByEmailAndProductId(String email, Long productId);

    Cart findByUser_IdAndProduct_Id(Long userId, Long productId);

    List<Cart> findByUser(User user);
}
