package com.jang.cardexample.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "ORG_INFO")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class OrgInfo {
    @Id
    @Column(length = 10)
    private String orgCode;

    @Column(nullable = false, length = 100)
    private String orgName;

    @Column(length = 100)
    private String contactInfo;

    @Column(length = 200)
    private String homepage;
}
