package com.jang.cardexample.repository;

import com.jang.cardexample.entity.Card;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepository extends JpaRepository<Card, Long> {
}
