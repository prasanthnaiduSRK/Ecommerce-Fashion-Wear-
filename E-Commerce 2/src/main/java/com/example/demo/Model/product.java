package com.example.demo.Model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class product
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "PRODUCT_NAME")
    private String productName;

    @Column(name = "PRICE")
    private int price;

    @Column(name = "CATEGORY")
    private String category;

    @Column(name = "SELLER")
    private String seller;

    @Column(name = "IMAGE_URL")
    private String imageurl;

    @Column(name = "DESCRIPTION")
    private String description;

    @Column(name = "Stock")
    private int stock;

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Long getId()
        {
          return id;
       }

    public int  getPrice()
    {
        return price;
    }
    public void setPrice(int price)
    {
        this.price = price;
    }
}
