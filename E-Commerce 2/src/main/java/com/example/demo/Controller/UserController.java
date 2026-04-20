package com.example.demo.Controller;

import com.example.demo.Model.User;
import com.example.demo.Service.MyUserDetailsService;
import com.example.demo.Model.UserDTO;
import com.example.demo.Service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class UserController
{
    @Autowired
    public MyUserDetailsService myUserDetailsService;

//    @Autowired
//    private UserRepository userrepository;

    @Autowired
    private UserService userservice;

    @PostMapping("/signup")
    public User saveuser( @Valid @RequestBody UserDTO userdto)
    {
        return userservice.saveuser(userdto);
    }

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody UserDTO userdto)
    {
        User loggedUser = userservice.login
                (userdto.getEmail(),
                userdto.getPassword(),
                 userdto.getRole(),
                userdto.getName());

        if (loggedUser != null)
        {
            //return ResponseEntity.ok(loggedUser);
            //String token = userservice.verify(userdto);
            Map<String, Object> response = userservice.verify(userdto);
            System.out.println("Returning response " + response);
            return response;
        }
        throw new RuntimeException("Invalid login");
    }
}