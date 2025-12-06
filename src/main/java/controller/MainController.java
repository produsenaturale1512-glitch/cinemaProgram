package com.cinema.controller;

import com.cinema.model.Film;
import com.cinema.service.CinemaService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class MainController {
    private final CinemaService cinemaService;

    public MainController(CinemaService cinemaService) {
        this.cinemaService = cinemaService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("filme", cinemaService.getAllFilme());
        return "index";
    }

    @PostMapping("/add-film")
    public String addFilm(Film film) {
        cinemaService.addFilm(film);
        return "redirect:/";
    }
}
