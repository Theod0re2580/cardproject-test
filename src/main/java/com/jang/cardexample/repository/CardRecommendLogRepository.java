package com.jang.cardexample.repository;

import com.jang.cardexample.entity.CardRecommendLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRecommendLogRepository extends JpaRepository<CardRecommendLog, Long> {
}
