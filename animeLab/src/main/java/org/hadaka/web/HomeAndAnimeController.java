package org.hadaka.web;

import org.hadaka.exceptions.AnimeNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeAndAnimeController {

    @GetMapping("")
    public String home(Model model) {

        System.out.println("To Welcome Page");
        return "welcome";
    }

    @GetMapping("/anime/{id}")
    public String details(@PathVariable Long id, Model model) {

        if(id == 0)
            throw new AnimeNotFoundException(Math.toIntExact(id));

        System.out.println("4. AnimeController.details(" + id + ")");
        return "anime-details";
    }

    @ExceptionHandler(AnimeNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String notFound(AnimeNotFoundException ex, Model model) {
        model.addAttribute("message", ex.getMessage());
        return "error";
    }


}
