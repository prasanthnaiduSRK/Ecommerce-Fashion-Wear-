package com.example.demo.Service;

import com.example.demo.Model.product;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class productService
{
    @Autowired
    public ProductRepository productRepository;

    public List<product> SearchProducts(String keyword)
    {
        return productRepository.Searchproducts(keyword);
    }
    public product saveproduct(product product)
    {
        return productRepository.save(product);
    }

    public void removeproduct(Long productId)
    {
        productRepository.deleteById(productId);
    }

    public product updatequantity(Long id, int change)
    {
        product product = productRepository.findById(id).orElseThrow();
        int quantity = product.getStock() + change;
        if(quantity<=0)
        {
            productRepository.deleteById(id);
            return null;
        }
        product.setStock(quantity);
        return productRepository.save(product);
    }
}
