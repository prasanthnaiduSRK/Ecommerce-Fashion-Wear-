package com.example.demo.Service;

import com.example.demo.Model.Cart;
import com.example.demo.Model.User;
import com.example.demo.Model.product;
import com.example.demo.repository.CartRepository;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService
{
    @Autowired
    private CartRepository cartRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public List<Cart> getCart()
    {
        return cartRepository.findAll();
    }

    public Cart cartitems(Long productId , String email)
    {
        User user = userRepository.findByEmail(email);
        Long id = user.getId();
        Optional<product> p = productRepository.findById(productId);

       // Cart existing = cartRepository.findByEmailAndProductId(email, productId);
        Cart existing = cartRepository.findByUser_IdAndProduct_Id(user.getId(), productId);

        if(existing != null)
        {
            existing.setQuantity(existing.getQuantity() + 1);
            return cartRepository.save(existing);
        }

        Cart cart = new Cart();
        cart.setEmail(email);
        cart.setProduct(p.get());
        cart.setQuantity(1);
        cart.setUser(user);

        return cartRepository.save(cart);
    }


    public Cart setquantity(Long id, int change)
    {
        Cart cart = cartRepository.findById(id).orElseThrow();

        int newquantity = cart.getquantity() + change;

        if(newquantity<=0)
        {
            cartRepository.deleteById(id);
            return null;
        }
        cart.setQuantity(newquantity);
        return cartRepository.save(cart);
    }

    public List<Cart> getUserCart(String email)
    {
        User user = userRepository.findByEmail(email);
        return cartRepository.findByUser(user);
    }
}
