package org.example.identityservice.controller;

import org.example.identityservice.dto.AuthRequest;
import org.example.identityservice.entity.UserModel;
import org.example.identityservice.service.AuthService;
import org.example.identityservice.service.KeycloakService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
//    @Autowired
//    private AuthenticationManager authenticationManager;

    @Autowired
    private AuthService authService;

    @Autowired
    private KeycloakService keycloakService;

    @PostMapping("/reg")
    public String addNewUser(@RequestBody UserModel userModel){
        return authService.saveUser(userModel);
    }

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

    @PostMapping("/token")
    public String getToken(@RequestBody AuthRequest authRequest){
        keycloakService.getToken(authRequest.getUsername(), authRequest.getPassword()).subscribe(data -> {
            // Работа с данными
            System.out.println("Полученные данные: " + data);
            System.out.println("+++++++++++++++++++++++++++++\n" + data.get("refresh_token"));
            authService.validateToken(String.valueOf(data.get("refresh_token")));
        }, error -> {
            // Обработка ошибки
            System.err.println("Ошибка: " + error.getMessage());
        });

        keycloakService.getToken(authRequest.getUsername(), authRequest.getPassword()).map(data -> {
            System.out.println("Данные: " + data);
            return data;
        });
        return keycloakService.getToken(authRequest.getUsername(), authRequest.getPassword()).map(data -> {
            System.out.println("Данные: " + data);
            return data;
        }).toString();
    }


//    @GetMapping("/validate")
//    public String validateToken(@RequestParam("token") String token){
//        authService.validateToken(token);
//        return "Token is valid";
//    }
}
