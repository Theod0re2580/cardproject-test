package com.jang.cardexample.service;

import com.jang.cardexample.dao.RecommendQueryDao;
import com.jang.cardexample.dto.CardDto;
import com.jang.cardexample.entity.Card;
import com.jang.cardexample.repository.CardRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CardServiceImpl implements CardService {

    private final CardRepository cardRepository;
    private final RecommendQueryDao recommendQueryDao;

    @Override
    public List<Card> findAllCards() {
        return cardRepository.findAll();
    }

    @Override
    public List<CardDto> findTopRecommendedCards(int limit) {
        return recommendQueryDao.findTopRecommendedCards(limit);
    }
}
