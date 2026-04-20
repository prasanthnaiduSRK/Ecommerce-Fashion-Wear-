package com.example.demo.Service;

import com.example.demo.Model.User;
import com.example.demo.Model.Userprinciples;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class MyUserDetailsService implements UserDetailsService
{
    @Autowired
    private UserRepository userRepository;
//
//    @Autowired
//    private JWTService jwtservice;

//    @Autowired
//     AuthenticationManager authManager;
    
//    @Autowired
//    private  PasswordEncoder passwordEncoder;
//
//    public MyUserDetailsService(PasswordEncoder passwordEncoder)
//    {
//        this.passwordEncoder = passwordEncoder;
//    }
//    public User saveuser(@Valid UserDTO userdto)
//    {
//        User user = new User();
//        user.setname(userdto.getName());
//        user.setEmail(userdto.getEmail());
//        String encodedPassword = passwordEncoder.encode(userdto.getPassword());
//        user.setPassword(encodedPassword);
//        user.setRole(userdto.getRole());
//
//        return userRepository.save(user);
//    }
//    public User login(String email, String password, String role)
//    {
//        User user = userRepository.findByEmail(email);
//
//        if (user != null &&
//                user.getEmail().equals(email) &&
//                passwordEncoder.matches(password, user.getPassword()))
//               // user.getRole().equals(role))
//
//        {
//            return user;
//        }
//        System.out.println(password);
//        System.out.println(user.getPassword());
//        System.out.println(passwordEncoder.matches(password, user.getPassword()));
//         return null;
//
//    }

//    @Override
//    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
//    {
//        User user = userRepository.findByEmail(email);
//        System.out.println("username");
//        return new Userprinciples(user);
//    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException
    {
        User user = userRepository.findByEmail(email);
        if (user == null)
        {
            throw new UsernameNotFoundException("User not found");
        }
        System.out.println("EMAIL ENTERED: " + email);
       // System.out.println("USER FOUND: " + user);
        return new Userprinciples(user);
    }
//    public String verify(User user)
//    {
//         Authentication authentication = authManager.authenticate
//                 (new UsernamePasswordAuthenticationToken(user.getEmail(),user.getPassword()));
//         if(authentication.isAuthenticated())
//         {
//             return jwtservice.generateToken(user.getEmail());
//         }
//         return "fail";
//    }
}