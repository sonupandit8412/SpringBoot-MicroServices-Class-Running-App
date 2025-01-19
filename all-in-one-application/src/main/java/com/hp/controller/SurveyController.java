package com.hp.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/survey")
public class SurveyController {

    @GetMapping
    public String showSurveyForm() {
        return "survey";
    }

    @PostMapping
    public String processSurveyForm(@RequestParam List<Integer> selectedAnswers) {
        // Process the selected answers here
        return "redirect:/survey/thankyou";
    }

    @GetMapping("/thankyou")
    public String showThankYouPage() {
        return "thankyou";
    }
}
