package com.internship.user.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.internship.user.Entity.User;
import java.util.Optional;

public interface UserRepo extends JpaRepository<User, Long>{
    Optional<User> findByEmail(String email);
}