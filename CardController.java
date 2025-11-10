package com.jang.cardexample.controller;

import com.jang.cardexample.dto.CardDto;
import com.jang.cardexample.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@Controller
@RequestMapping("/card")
@RequiredArgsConstructor
public class CardController {

    private final CardService cardService;

    // 카드 리스트
    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("cards", cardService.findAllCards());
        model.addAttribute("recommendList", cardService.findTopRecommendedCards(5));
        return "card/list";
    }

    // 카드 등록 페이지
    @GetMapping("/add")
    public String addCardForm(Model model) {
        model.addAttribute("cardDto", new CardDto()); // 빈 DTO를 추가
        return "card/add"; // 카드 등록 폼 페이지
    }

    // 카드 등록 처리
    @PostMapping("/add")
    public String addCard(@ModelAttribute CardDto cardDto) {
        cardService.addCard(cardDto); // 카드 등록
        return "redirect:/card/list"; // 등록 후 카드 목록으로 리다이렉트
    }

    // 카드 수정 페이지
    @GetMapping("/edit/{id}")
    public String editCardForm(@PathVariable Long id, Model model) {
        CardDto cardDto = cardService.findCardById(id);
        model.addAttribute("cardDto", cardDto);
        return "card/edit"; // 카드 수정 폼 페이지
    }

    // 카드 수정 처리
    @PostMapping("/edit/{id}")
    public String editCard(@PathVariable Long id, @ModelAttribute CardDto cardDto) {
        cardService.updateCard(id, cardDto); // 카드 수정
        return "redirect:/card/list"; // 수정 후 카드 목록으로 리다이렉트
    }

    // 카드 삭제 처리
    @PostMapping("/delete/{id}")
    public String deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id); // 카드 삭제
        return "redirect:/card/list"; // 삭제 후 카드 목록으로 리다이렉트
    }
}
