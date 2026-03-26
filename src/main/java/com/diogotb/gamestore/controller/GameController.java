package com.diogotb.gamestore.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.diogotb.gamestore.model.Game;
import com.diogotb.gamestore.repository.GameRepository;

@Controller
public class GameController {

    private final GameRepository gameRepository;

    public GameController(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @GetMapping("/game-list")
    public ModelAndView gameList() {
        ModelAndView modelAndView = new ModelAndView("games/list");
        modelAndView.addObject("games", gameRepository.findAll());
        return modelAndView;
    }

    @GetMapping("/game-add")
    public ModelAndView gameAddForm() {
        ModelAndView modelAndView = new ModelAndView("games/add");
        modelAndView.addObject("game", new Game());
        return modelAndView;
    }

    @PostMapping("/game-add")
    public String createGame(@ModelAttribute Game game) {
        gameRepository.save(game);
        return "redirect:/game-list";
    }
}
