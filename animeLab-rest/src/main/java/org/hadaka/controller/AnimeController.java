package org.hadaka.controller;

import jakarta.validation.Valid;
import org.hadaka.dto.AnimeRequestDTO;
import org.hadaka.dto.AnimeResponseDTO;
import org.hadaka.entity.Anime;
import org.hadaka.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@RestController
@RequestMapping
public class AnimeController {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping("")
    public ResponseEntity<String> home() {
        System.out.println("Inside Welcome Page");
        return ResponseEntity.ok("Welcome to my Anime App :)");
    }

    @GetMapping("/anime/{id}")
    public ResponseEntity<AnimeResponseDTO> details(@PathVariable Long id) {

        System.out.println("Inside anime details page");
        AnimeResponseDTO animeResponseDTO = animeService.getAnimeById(id);

        return ResponseEntity.ok(animeResponseDTO);
    }

    @GetMapping("/about")
    public ResponseEntity<String> about() {
        System.out.println("Inside about page");
        return ResponseEntity.ok("Welcome to my about page :)");
    }

    @GetMapping("/animes")
    public ResponseEntity<List<AnimeResponseDTO>> listAnimes() {
        System.out.println("Inside list animes page");

        List<AnimeResponseDTO> animeList = animeService.getAllAnimes();

        return ResponseEntity.ok(animeList);
    }

    @PostMapping("/animes/create")
    public ResponseEntity<String> createNewAnime(@RequestBody @Valid AnimeRequestDTO animeRequestDTO) {
       System.out.println("Inside create new anime page");

        animeService.saveAnime(animeRequestDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body("Anime Created successfully!");
    }


//    @PutMapping("/animes/update")
//    public ResponseEntity<String> updateAnime(@RequestBody @Valid Anime anime) {
//        System.out.println("Inside update new anime ");
//
//        animeService.update(anime);
//
//        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Anime updated successfully!");
//    }


    @DeleteMapping("/animes/{id}")
    public ResponseEntity<String> deleteAnime(@PathVariable Long id) {

        animeService.deleteAnime(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Anime Deleted successfully!");
    }
}
