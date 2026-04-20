package com.example.demo.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.ToString;

import java.util.List;

@Entity
@Data
@ToString(exclude = "carts")
@Table(name = "users")
public class User
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Column(name = "name")
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    @Column(name = "password")
    @NotNull
    private String password;
    @Column(name = "role")
    private String role;

    @OneToMany(mappedBy = "user",cascade = CascadeType.ALL)
    private List<Cart> carts;

    public  Long getId()
    {
        return id;
    }

    public String getName()
    {

        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
       this.email = email;
    }
    public void setPassword(String password)
    {
      this.password = password;
    }

    public String getPassword()
    {
        return password;

    }

    public String getRole()
    {
        return role;
    }

    public void setname(String name)
    {
        this.name = name;
    }

    public void setRole(String role)
    {
        this.role = role;
    }
}


