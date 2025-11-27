package com.example.lab.controllers;

import com.example.lab.Entity.Country;
import com.example.lab.services.CountryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class CountryController {

    private final CountryService countryService;

    @GetMapping("/countries")
    public String list(Model model) {
        model.addAttribute("countries", countryService.getAll());
        return "countries";
    }
}
