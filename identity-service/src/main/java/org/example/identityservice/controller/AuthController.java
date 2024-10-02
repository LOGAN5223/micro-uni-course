package org.example.identityservice.controller;

import org.example.identityservice.dto.AuthRequest;
import org.example.identityservice.dto.RegRequest;
import org.example.identityservice.service.KeycloakService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
//    @Autowired
//    private AuthenticationManager authenticationManager;
//
//    @Autowired
//    private AuthService authService;
//    @PostMapping("/reg")
//    public String addNewUser(@RequestBody UserModel userModel){
//        return authService.saveUser(userModel);
//    }
//
//    @PostMapping("/token")
//    public String getToken(@RequestBody AuthRequest authRequest){
//        Authentication authentication = authenticationManager.authenticate(
//                new UsernamePasswordAuthenticationToken(authRequest.getUsername(), authRequest.getPassword())
//        );
//        if(authentication.isAuthenticated()){
//            return authService.generateToken(authRequest.getUsername());
//        }
//        else {
//            throw new RuntimeException("Auth failed");
//        }
//    }
//
//    @GetMapping("/validate")
//    public String validateToken(@RequestParam("token") String token){
//        authService.validateToken(token);
//        return "Token is valid";
//    }
    @Autowired
    private KeycloakService keycloakService;

    @PostMapping("/token")
    public Mono<Map<String, Object>> getToken(@RequestBody AuthRequest authRequest) {
        return keycloakService.getToken(authRequest.getUsername(), authRequest.getPassword());
    }

    @PostMapping("/reg")
    public String createUser(@RequestBody RegRequest regRequest) {
        return keycloakService.createUser(regRequest.getUsername(), regRequest.getPassword(), regRequest.getEmail(), regRequest.getFirstName(), regRequest.getLastName());
    }
}
