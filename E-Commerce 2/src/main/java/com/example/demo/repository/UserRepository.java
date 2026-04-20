package com.example.demo.repository;


import com.example.demo.Model.Cart;
import com.example.demo.Model.User;
import com.example.demo.Model.UserDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Long>
{
    boolean existsByEmail(String email);
    User findByEmail(String email);

 //   List<Cart> findByUser(User user);
}
