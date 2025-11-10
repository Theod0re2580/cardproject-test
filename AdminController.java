package com.jang.cardexample.controller;

import com.jang.cardexample.dto.CardDto;
import com.jang.cardexample.service.CardService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/card")
@RequiredArgsConstructor
public class AdminController {

    private final CardService cardService;

    // 카드 등록 페이지 (관리자만 접근 가능)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/add")
    public String addCardForm(Model model) {
        model.addAttribute("cardDto", new CardDto()); // 빈 DTO를 추가
        return "card/add"; // 카드 등록 폼 페이지
    }

    // 카드 등록 처리 (관리자만 접근 가능)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/add")
    public String addCard(@ModelAttribute CardDto cardDto) {
        cardService.addCard(cardDto); // 카드 등록
        return "redirect:/card/list"; // 등록 후 카드 목록으로 리다이렉트
    }

    // 카드 수정 페이지 (관리자만 접근 가능)
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/edit/{id}")
    public String editCardForm(@PathVariable Long id, Model model) {
        CardDto cardDto = cardService.findCardById(id);
        model.addAttribute("cardDto", cardDto);
        return "card/edit"; // 카드 수정 폼 페이지
    }

    // 카드 수정 처리 (관리자만 접근 가능)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/edit/{id}")
    public String editCard(@PathVariable Long id, @ModelAttribute CardDto cardDto) {
        cardService.updateCard(id, cardDto); // 카드 수정
        return "redirect:/card/list"; // 수정 후 카드 목록으로 리다이렉트
    }

    // 카드 삭제 (관리자만 접근 가능)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/delete/{id}")
    public String deleteCard(@PathVariable Long id) {
        cardService.deleteCard(id); // 카드 삭제
        return "redirect:/card/list"; // 삭제 후 카드 목록으로 리다이렉트
    }
}
