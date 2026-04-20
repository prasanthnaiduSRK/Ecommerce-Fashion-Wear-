package com.example.demo.Controller;


import com.example.demo.Model.Order;
import com.example.demo.Model.product;
import com.example.demo.Service.OrderService;
import com.example.demo.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "*")
public class Ordercontroller
{
    @Autowired
    public OrderService orderservice;

    @PostMapping("/product/{id}")
    public Order orderproduct(@PathVariable Long id,
                              @RequestParam int change
                              )
    {
        return orderservice.saveorder(id,change);
    }
}
