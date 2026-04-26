package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloController {

    private final AiService aiService;

    public HelloController(AiService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/hello")
    public String helloGet() {
        return "hello";
    }

    @PostMapping("/hello")
    public String helloPost(@RequestParam String question, Model model) {
        String answer = aiService.ask(question);
        model.addAttribute("answer", answer);
        return "hello";
    }
}