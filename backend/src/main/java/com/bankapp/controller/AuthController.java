package com.bankapp.controller;

import com.bankapp.entity.User;
import com.bankapp.repository.UserRepository;
import com.bankapp.config.JwtService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

 private final UserRepository userRepository;
 private final JwtService jwtService;

 public AuthController(UserRepository userRepository,
                       JwtService jwtService){

  this.userRepository=userRepository;
  this.jwtService=jwtService;
 }

 @PostMapping("/register")
 public String register(@RequestBody User user){

  userRepository.save(user);

  return jwtService.generateToken(user.getEmail());
 }

}