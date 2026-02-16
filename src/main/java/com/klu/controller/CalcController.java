package com.klu.controller;

import com.klu.model.Calculator;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CalcController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("calc", new Calculator());
        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute("calc") Calculator calc) {
        calc.add();
        return "result";
    }
}
