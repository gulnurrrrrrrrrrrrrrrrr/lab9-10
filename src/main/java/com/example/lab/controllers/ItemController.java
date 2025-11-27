package com.example.lab.controllers;

import com.example.lab.dtos.ItemDto;
import com.example.lab.services.CountryService;
import com.example.lab.services.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;
    private final CountryService countryService;

    @GetMapping("/items")
    public String list(Model model) {
        model.addAttribute("items", itemService.getAll());
        return "items";
    }

    @GetMapping("/items/create")
    public String createPage(Model model) {
        model.addAttribute("dto", new ItemDto());
        model.addAttribute("countries", countryService.getAll());
        return "item-create";
    }

    @PostMapping("/items/create")
    public String create(@ModelAttribute ItemDto dto) {
        itemService.create(dto);
        return "redirect:/items";
    }
}
