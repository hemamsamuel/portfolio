package com.hemamsamuel.portfolio.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.hemamsamuel.portfolio.models.Project;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        List<Project> projects = List.of(
                new Project("Portfolio Website",
                        "Built with Java, Spring Boot and Thymeleaf.",
                        "Java, Spring Boot, Thymeleaf",
                        "https://github.com/hemamsamuel/portfolio")
        );
        model.addAttribute("projects", projects);
        return "index";
    }
}