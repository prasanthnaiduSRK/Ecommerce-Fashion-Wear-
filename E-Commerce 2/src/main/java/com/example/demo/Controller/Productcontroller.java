package com.example.demo.Controller;

import com.example.demo.Model.product;
import com.example.demo.Service.productService;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")
public class Productcontroller
{
    @Autowired
    public productService productService;

    private final ProductRepository productRepository;

    public Productcontroller(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }
    @GetMapping
    public List<product> getAllProducts()
    {
        return productRepository.findAll();
    }
    @GetMapping("/product/search")
    public ResponseEntity <List<product>> Searchproducts(@RequestParam String keyword)
    {
        List<product>products = productService.SearchProducts(keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }
    @PostMapping("/add")
    public product createProduct(@RequestBody product product)
    {
        return productService.saveproduct(product);
    }
    @DeleteMapping("/delete/{id}")
    public String removeproduct(@PathVariable product id)
    {
         productService.removeproduct(id.getId());
         return "product removed successfully";
    }
    @PutMapping("/update/{id}")
    public product updateproduct(@PathVariable Long id,
                                @RequestParam int change)
    {
       return  productService.updatequantity(id,change);
    }

}
