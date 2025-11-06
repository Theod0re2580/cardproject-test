package com.jang.cardexample.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "USERS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(nullable = false, length = 100)
    private String username;

    @Column(nullable = false, unique = true, length = 150)
    private String userEmail;

    @Column(nullable = false, length = 200)
    private String userPw;

    private LocalDate birth;

    @Column(length = 1)
    private String gender;

    private LocalDate createdAt = LocalDate.now();
}
