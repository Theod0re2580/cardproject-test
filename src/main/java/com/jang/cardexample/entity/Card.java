package com.jang.cardexample.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "CARDS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long cardId;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne
    @JoinColumn(name = "org_code")
    private OrgInfo orgInfo;

    @Column(nullable = false, length = 200)
    private String cardName;

    @Column(length = 2)
    private String cardType;

    @Column(length = 1)
    private String cardMember;

    private LocalDate regDate = LocalDate.now();
}
