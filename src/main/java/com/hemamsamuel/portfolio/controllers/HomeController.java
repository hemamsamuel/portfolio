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
                new Project("InkLink",
                        "Writing center software I'm building for appointments and tutoring sessions. Work in progress.",
                        "Python, Django",
                        ""),
                new Project("ClearBooks",
                        "Senior capstone built with a 4-person team: a double-entry accounting app. I was the project manager and built the Balance Sheet and Income Statement reports with custom date ranges and PDF download.",
                        "Java, Spring Boot, Accounting, PDF reports",
                        ""),
                new Project("TestPilot",
                        "A chatbot that writes software tests for you. It uses an LLM and MCP, and reached 95% instruction and 76% branch coverage.",
                        "Java, Spring Boot, JUnit, JaCoCo, GitHub Actions",
                        ""),
                new Project("ChiQuiz",
                        "1st place out of 30+ teams at a Google-sponsored hackathon. Real-time quizzes that guide you around Chicago.",
                        "Python, React, PostgreSQL, OAuth2",
                        ""),
                new Project("This Portfolio",
                        "The site you are looking at, built from scratch.",
                        "Java, Spring Boot, Thymeleaf, CSS, JavaScript",
                        "https://github.com/hemamsamuel/portfolio")
        );

        model.addAttribute("projects", projects);
        return "index";
    }
}