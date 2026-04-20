package com.example.demo.Controller;

import com.example.demo.Model.Cart;
import com.example.demo.Model.User;
import com.example.demo.Model.product;
import com.example.demo.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin(origins = "*")
public class CartController
{

    @Autowired
    private CartService cartservice;


    @GetMapping("/load")
    public List<Cart> getcart(@RequestParam String email)
    {
        return cartservice.getUserCart(email);
    }

    @PostMapping("/add")
    public Cart cartitems(@RequestParam Long productId,
                          Authentication authentication)
    {

        String email = authentication.getName();

        //System.out.println(cart);
        return cartservice.cartitems(productId,email);
    }
    @PutMapping("/update/{id}")
    public Cart setquantity(@PathVariable Long id,
                            @RequestParam int change)
    {
        return cartservice.setquantity(id, change);
    }
}