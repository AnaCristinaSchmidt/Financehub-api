package com.financehub.api.repository;

import com.financehub.api.entity.Category;
import com.financehub.api.enums.CategoryType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
    List<Category> findByUserIdAndActiveTrue(Long userId);
    List<Category> findByUserIdAndTypeAndActiveTrue(Long userId, CategoryType type);
    Optional<Category> findByIdAndUserId(Long id, Long userId);
}
