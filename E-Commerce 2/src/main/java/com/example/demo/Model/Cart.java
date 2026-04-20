package com.example.demo.Model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "cartitems")
public class Cart
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
  //  @Column(name = "Product")
    //private String product;
    @Version
    private Long version;
    @Column(name = "Email")
    private String email;
    @Column(name = "Price")
    private String price;
    @Column(name = "imageurl")
    private String imageurl;
    @Column(name = "quantity")
    private int quantity = 1;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private product product;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public product getProduct() {
        return product;
    }

    public void setProduct(product product) {
        this.product = product;
    }

    public int getQuantity()
    {
        return quantity;
    }

    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }

    public Long getId()
    {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

//    public String getProduct()
//    {
//        return product;
//    }
//    public void setProduct(String product)
//    {
//        this.product = product;
//    }
    public String getEmail()
    {
        return email;
    }
    public void setEmail(String email)
    {
        this.email = email;
    }
    public String getImageurl()
    {
        return imageurl;
    }
    public void setImageurl(String imageurl)
    {
        this.imageurl = imageurl;
    }
    public String getPrice()
    {
        return price;
    }
    public void setPrice(String price)
    {
        this.price = price;
    }

    public int getquantity()
    {
        return quantity;
    }
}