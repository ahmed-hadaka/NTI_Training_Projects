package org.hadaka.animelabboot.controller;

import jakarta.validation.Valid;
import org.hadaka.animelabboot.dto.AnimeRequestDTO;
import org.hadaka.animelabboot.dto.AnimeResponseDTO;
import org.hadaka.animelabboot.entity.Anime;
import org.hadaka.animelabboot.exception.AnimeNotFoundException;
import org.hadaka.animelabboot.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/animes")
public class AnimeController {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimeResponseDTO> details(@PathVariable Long id) throws AnimeNotFoundException {

        System.out.println("Inside anime details");
        AnimeResponseDTO animeResponseDTO = animeService.getAnimeById(id);

        return ResponseEntity.ok(animeResponseDTO);
    }

    @GetMapping("/about")
    public ResponseEntity<String> about() {
        System.out.println("Inside about ");
        return ResponseEntity.ok("Welcome to my about :)");
    }

    @GetMapping("/list")
    public ResponseEntity<List<AnimeResponseDTO>> listAnimes(@RequestParam(value = "keyword",required = false) String keyword) {
        System.out.println("Inside list animes");

        List<AnimeResponseDTO> animeList = animeService.getAllAnimes(keyword);

        return ResponseEntity.ok(animeList);
    }

    @PostMapping("/create")
    public ResponseEntity<String> createNewAnime(@ModelAttribute @Valid AnimeRequestDTO animeRequestDTO, @RequestParam MultipartFile photoFile) throws IOException {
       System.out.println("Inside create new anime page");

        animeService.saveAnime(animeRequestDTO, photoFile);

        return ResponseEntity.status(HttpStatus.CREATED).body("Anime Created successfully!");
    }


    @PutMapping("/update")
    public ResponseEntity<String> updateAnime(@RequestBody @Valid Anime anime) throws AnimeNotFoundException {
        System.out.println("Inside update anime ");

        animeService.update(anime);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Anime updated successfully!");
    }


    @PatchMapping("/update")
    public ResponseEntity<String> partialUpdateAnime(@RequestBody @Valid Anime anime) throws AnimeNotFoundException {
        System.out.println("Inside partial update anime ");

        animeService.update(anime);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body("Anime updated successfully!");
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAnime(@PathVariable Long id) throws AnimeNotFoundException {

        animeService.deleteAnime(id);

        return ResponseEntity.status(HttpStatusCode.valueOf(204)).body("Anime Deleted successfully!");
    }

}
