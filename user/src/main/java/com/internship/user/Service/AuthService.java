package com.internship.user.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import java.util.*;
import com.internship.user.Config.JWTProvider;
import com.internship.user.DTO.*;
import com.internship.user.Entity.User;
import com.internship.user.Repository.UserRepo;

@Service
public class AuthService{

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String register(RegisterRequest request){
        if(userRepo.findByEmail(request.email()).isPresent()){
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setName(request.name());
        user.setRole(request.role());
        userRepo.save(user);
        return "User registered successfully";
    }

    public String login(LoginRequest request){
        User user=userRepo.findByEmail(request.email()).orElseThrow(() -> new RuntimeException("Invalid Email"));

        if(!passwordEncoder.matches(request.password() , user.getPassword())) throw new RuntimeException("Invalid Password");

        // Attach role from DB as authority
        Authentication auth = new UsernamePasswordAuthenticationToken(
            user.getEmail(),
            null,
            List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole())) // This is key
        );     

        return JWTProvider.generateToken(auth);
    }
}