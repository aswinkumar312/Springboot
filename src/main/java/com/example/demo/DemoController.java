package com.example.demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DemoController {

    @GetMapping("/")
    public String home() {
        return "index"; // matches index.html in src/main/resources/templates
    }

    @PostMapping("/click")
    public String handleClick(@RequestParam String choice, Model model) {
        model.addAttribute("message","You clicked " + choice);
        return "index";
    }
}

