package org.hadaka.controller;

import jakarta.validation.Valid;
import org.hadaka.model.Anime;
import org.hadaka.exception.AnimeNotFoundException;
import org.hadaka.service.AnimeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class AnimeController {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping("")
    public String home(Model model) {
        System.out.println("Inside Welcome Page");
        return "welcome";
    }

    @GetMapping("/anime/{id}")
    public String details(@PathVariable Long id, Model model) {

        System.out.println("Inside anime details page");
        Anime anime = animeService.getAnimeById(id);

        model.addAttribute("anime", anime);
        return "anime-details";
    }

    @GetMapping("/about")
    public String about(Model model) {
        System.out.println("Inside about page");
        return "about";
    }

    @GetMapping("/animes")
    public String listAnimes(Model model) {
        System.out.println("Inside list animes page");

        List<Anime> animeList = animeService.getAllAnimes();

        model.addAttribute("animeList", animeList);
        return "anime-list";
    }


    @GetMapping("/animes/new")
    public String getAnimeForm(Model model) {
        System.out.println("Inside create new anime page");
        if (!model.containsAttribute("anime")) {
            model.addAttribute("anime", new Anime());
        }
        return "anime-form";
    }

    @PostMapping("/animes/create")
    public String createNewAnime(@ModelAttribute("anime") @Valid Anime anime, BindingResult result, Model model, RedirectAttributes flash) {
        IO.println(anime.getName());
        if (result.hasErrors()) {
            flash.addFlashAttribute(BindingResult.MODEL_KEY_PREFIX + "anime", result);
            flash.addFlashAttribute("anime", anime);
            return "redirect:/animes/new";
        }

        System.out.println("Inside create new anime page");

        animeService.saveAnime(anime);

        flash.addFlashAttribute("message", "Anime "+anime.getName()+" Saved successfully.");
        return "redirect:/animes";
    }


    @DeleteMapping("/animes/{id}")
    public String deleteAnime(@PathVariable Long id, Model model,  RedirectAttributes flash) {

        animeService.deleteAnime(id);

        flash.addFlashAttribute("message", "Anime Id = "+id+" Deleted successfully.");
        return "redirect:/animes";
    }


    @InitBinder("anime")
    void initAnimeBinder(WebDataBinder binder) {
        binder.setAllowedFields("name", "email");
    }

}
