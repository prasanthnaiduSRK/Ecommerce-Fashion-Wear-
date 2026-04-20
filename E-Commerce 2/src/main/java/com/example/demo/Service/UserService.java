package com.example.demo.Service;

import com.example.demo.Model.User;
import com.example.demo.Model.UserDTO;
import com.example.demo.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService
{
    @Autowired
    UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JWTService jwtservice;

    public UserService(PasswordEncoder passwordEncoder)
    {
        this.passwordEncoder = passwordEncoder;
    }

    public User saveuser(@Valid UserDTO userdto)
    {
        User user = new User();
        user.setname(userdto.getName());
        user.setEmail(userdto.getEmail());
        String encodedPassword = passwordEncoder.encode(userdto.getPassword());
        user.setPassword(encodedPassword);
        user.setRole(userdto.getRole());

        return userRepository.save(user);
    }

    public User login(String email, String password, String role, String name)
    {
        User user = userRepository.findByEmail(email);

        if (user != null &&
                user.getEmail().equals(email) &&
                //user.getRole().equals(role)&&
                passwordEncoder.matches(password, user.getPassword()))
       // user.getRole().equals(role))

        {
            return user;
        }
        System.out.println(password);
        System.out.println(user.getPassword());
        System.out.println(passwordEncoder.matches(password, user.getPassword()));
        return null;
    }
    public Map<String, Object> verify(UserDTO userdto)
    {
        Authentication authentication = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        userdto.getEmail(),
                        userdto.getPassword()
                )
        );

        if (authentication.isAuthenticated())
        {
            User user = userRepository.findByEmail(userdto.getEmail());

            String token = jwtservice.generateToken(user.getEmail(), user.getRole());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("email", user.getEmail());
            response.put("role", user.getRole());

            return response;
        }

        throw new RuntimeException("Invalid login credentials");
    }
}