package com.example.ecommerce.controller;

import com.example.ecommerce.JwtRequest;
import com.example.ecommerce.JwtRespons;
import com.example.ecommerce.JwtUtil;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.UserRepository;
import com.example.ecommerce.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/users")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/register")
    public User userRegister(@RequestBody User user){
        return userService.userRegister(user);
    }

    @PostMapping("/login")
    public JwtRespons loginUser(@RequestBody JwtRequest jwtRequest){
        User user=userRepository.findByUsername(jwtRequest.getUsername());
        if(user!=null && user.getPassword().equals(jwtRequest.getPassword())){
            String tocken=jwtUtil.generateToken(user.getUserName());
            return new JwtRespons(tocken);

        }else {
            throw new RuntimeException("Invalid tocken");
        }
    }


}
