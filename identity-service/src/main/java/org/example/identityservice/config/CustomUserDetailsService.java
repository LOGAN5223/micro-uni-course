//package org.example.identityservice.config;
//
//import org.example.identityservice.repository.UserModelRepo;
//import org.example.identityservice.entity.UserModel;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.security.core.userdetails.UserDetails;
//import org.springframework.security.core.userdetails.UserDetailsService;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.stereotype.Component;
//
//import java.util.Optional;
//
//@Component
//public class CustomUserDetailsService implements UserDetailsService {
//    @Autowired
//    private UserModelRepo userModelRepo;
//    @Override
//    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
//        Optional<UserModel> userModel = userModelRepo.findByEmail(username);
//        return userModel.map(CustomUserDetails::new).orElseThrow(() -> new UsernameNotFoundException("user not found with name :" + username));
//    }
//}
