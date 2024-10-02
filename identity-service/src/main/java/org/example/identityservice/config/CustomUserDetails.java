//package org.example.identityservice.config;
//
//import org.example.identityservice.entity.UserModel;
//import org.springframework.security.core.GrantedAuthority;
//import org.springframework.security.core.userdetails.UserDetails;
//
//import java.util.Collection;
//
//public class CustomUserDetails implements UserDetails {
//    private String username;
//    private String password;
//
//    public CustomUserDetails(UserModel userModel){
//        this.username = userModel.getEmail();
//        this.password = userModel.getPassword();
//    }
//
//
//    @Override
//    public Collection<? extends GrantedAuthority> getAuthorities() {
//        return null;
//    }
//
//    @Override
//    public String getPassword() {
//        return password;
//    }
//
//    @Override
//    public String getUsername() {
//        return username;
//    }
//}
