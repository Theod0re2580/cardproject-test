package com.jang.cardexample.controller;

import com.jang.cardexample.dto.CardDto;
import com.jang.cardexample.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/card")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("cards", cardService.findAllCards());
        model.addAttribute("recommendList", cardService.findTopRecommendedCards(5));
        return "card/list";
    }
}
