//package org.example.identityservice.service;
//
//import org.example.identityservice.entity.UserModel;
//import org.example.identityservice.repository.UserModelRepo;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Service;
//
//@Service
//public class AuthService {
//    @Autowired
//    private UserModelRepo repo;
//
//    @Autowired
//    private PasswordEncoder passwordEncoder;
//
//    @Autowired
//    private JwtService jwtService;
//
//    public String saveUser(UserModel userModel){
//        userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
//        repo.save(userModel);
//        return "user added";
//    }
//
//    public String generateToken(String username){
//        return jwtService.generateToken(username);
//    }
//
//    public void validateToken(String token){
//        jwtService.validateToken(token);
//    }
//
//
//}
