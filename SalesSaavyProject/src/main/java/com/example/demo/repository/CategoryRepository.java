package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    // Used to look up a category by its string name (e.g., "Electronics")
    Optional<Category> findByCategoryName(String categoryName);
}