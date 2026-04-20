package com.example.demo.Service;


import com.example.demo.Model.Order;
import com.example.demo.Model.product;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService
{
    @Autowired
    public OrderRepository orderrepository;
    @Autowired
    public ProductRepository productRepository;

//    public Order saveorder(Long id, int change)
//    {
//        product product  = productRepository.findById(id).orElseThrow();
//        int Stock = product.getStock() - change;
//        if(Stock<=0)
//        {
//            productRepository.deleteById(id);
//            return null;
//        }
//        product.setStock(Stock);
//        return orderrepository.save(order);
//    }

    public Order saveorder(Long id, int change)
    {
        product product = productRepository.findById(id).orElseThrow();

        if(product.getStock() < change)
        {
            throw new RuntimeException("Out of stock");
        }

        int Stock = product.getStock() - change;

        product.setStock(Stock);
        productRepository.save(product);

        Order order = new Order();
        order.setProductname(order.getProductname());
        order.setPrice(order.getPrice());
       // order.setTotalPrice(product.getPrice() * change);

        return orderrepository.save(order);
    }

}
