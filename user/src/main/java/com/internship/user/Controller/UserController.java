package com.internship.user.Controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.internship.user.Entity.User;
import com.internship.user.Repository.UserRepo;
import org.springframework.security.core.Authentication;
import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController{

    @Autowired
    private UserRepo userRepo;

    // Any logged-in user
    @GetMapping("/profile")
    public ResponseEntity<User> getCurrentUser(Authentication auth){
        String email = auth.getName();
        User user = userRepo.findByEmail(email).orElseThrow();
        return ResponseEntity.ok(user);
    }

    // Only Admin
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllUsers(){
        List<User> users = userRepo.findAll();
        return ResponseEntity.ok(users);
    }
}
