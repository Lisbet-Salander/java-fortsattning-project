package se.jensen.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("pageTitle", "My first Java Project");
        model.addAttribute("message", "Welcome to my project!");

        return "home";
    }
}