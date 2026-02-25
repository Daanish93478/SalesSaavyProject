package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import com.example.demo.entity.JWTToken;

public interface JWTTokenRepository extends JpaRepository<JWTToken, Integer> {
    
    // Required for AuthService.validateToken(token) 
    // This allows the filter to check if the cookie token exists in your DB
    Optional<JWTToken> findByToken(String token);
    
    // Your existing query to find tokens by user ID
    @Query("SELECT t FROM JWTToken t WHERE t.user.userId = :userId")
    JWTToken findByUserId(@Param("userId") int userId);
}