package com.financehub.api.repository;

import com.financehub.api.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findByUserIdAndActiveTrue(Long userId);
    Optional<Card> findByIdAndUserId(Long id, Long userId);
}
