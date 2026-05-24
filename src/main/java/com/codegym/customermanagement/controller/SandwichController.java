package com.codegym.customermanagement.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SandwichController {
    @GetMapping("/")
    public String showForm() {
        return "index";
    }

    @PostMapping("/save")
    public String saveCondiments(
            @RequestParam(value = "condiment", required = false) String[] condiments,
            Model model) {

        if (condiments != null && condiments.length > 0) {
            model.addAttribute("selectedCondiments", condiments);
        } else {
            model.addAttribute("selectedCondiments", new String[0]);
        }

        return "result";
    }
}
