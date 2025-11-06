package com.jang.cardexample.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "CARD_BENEFIT")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CardBenefit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long benefitId;

    @ManyToOne
    @JoinColumn(name = "card_id")
    private Card card;

    @Column(length = 10)
    private String benefitType; // 할인 / 적립

    @Column(nullable = false, length = 100)
    private String category;

    private Double rate;

    private Long maxLimit;

    @Column(length = 300)
    private String description;
}
