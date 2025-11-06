package com.jang.cardexample.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "CARD_RECOMMEND_LOG")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CardRecommendLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "card_id")
    private Card card;

    private String reason;
    private Double matchScore;
    private LocalDateTime recommendedAt = LocalDateTime.now();
}
