package com.jang.cardexample.service;

import com.jang.cardexample.dto.CardDto;
import com.jang.cardexample.entity.Card;

import java.util.List;

public interface CardService {
    List<Card> findAllCards();
    List<CardDto> findTopRecommendedCards(int limit);
}
