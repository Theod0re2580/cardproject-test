package com.jang.cardexample.dto;

import lombok.Data;

@Data
public class CardDto {
    private Long cardId;
    private String cardName;
    private String orgName;
    private Double matchScore;
}