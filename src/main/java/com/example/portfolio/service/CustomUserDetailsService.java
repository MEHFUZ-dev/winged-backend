package com.example.portfolio.service;

import com.example.portfolio.CustomUserDetails;
import com.example.portfolio.repository.UserRepository;
import com.example.portfolio.entity.User;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.Objects;


@Component
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

//    public  String verify(User user) {
//        var u = userRepository.findByUsername(user.getUsername());
//        if(!Objects.isNull(u)){
//            return "7ef7e748fh83hfhyrfh4fr338ghg38gh783";
//        } else{
//            return "failure";
//        }
//    }

//    public static String verify(User user) {
//        var u = userRepository.findByUsername(user.getUsername());
//
//        if (!Objects.isNull(u)) {
//            return "success";
//        } else {
//            return "failure";
//        }
//    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username);
        if(Objects.isNull(user)){
            System.out.println("user not available");
            throw new UsernameNotFoundException("User not found");
        }
        return new CustomUserDetails(user);
    }
}
