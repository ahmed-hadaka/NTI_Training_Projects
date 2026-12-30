package org.hadaka.animelabboot.controller;

import com.example.demo.api.AnimeApi;
import com.example.demo.model.AnimePatchRequest;
import com.example.demo.model.AnimeRequest;
import com.example.demo.model.AnimeResponse;
import com.example.demo.model.AnimeUpdateRequest;
import org.hadaka.animelabboot.exception.AnimeNotFoundException;
import org.hadaka.animelabboot.service.AnimeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
public class AnimeController implements AnimeApi {

    private final AnimeService animeService;

    public AnimeController(AnimeService animeService) {
        this.animeService = animeService;
    }

    @Override
    public ResponseEntity<AnimeResponse> details(Long id) {
        System.out.println("Inside anime details");
        try {
            AnimeResponse animeResponse = animeService.getAnimeById(id);
            return ResponseEntity.ok(animeResponse);
        } catch (AnimeNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @Override
    public ResponseEntity<String> about() {
        System.out.println("Inside about ");
        return ResponseEntity.ok("Welcome to my about :)");
    }

    @Override
    public ResponseEntity<List<AnimeResponse>> listAnimes(String keyword) {
        System.out.println("Inside list animes");
        List<AnimeResponse> animeList = animeService.getAllAnimes(keyword);
        return ResponseEntity.ok(animeList);
    }

    @Override
    public ResponseEntity<String> createNewAnime(AnimeRequest anime, MultipartFile photoFile) {
        System.out.println("Inside create new anime page");
        try {
            animeService.saveAnime(anime, photoFile);
            return ResponseEntity.status(HttpStatus.CREATED).body("Anime Created successfully!");
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Failed to process photo file: " + e.getMessage());
        }
    }

    @Override
    public ResponseEntity<String> updateAnime(AnimeUpdateRequest animeUpdateRequest) {
        System.out.println("Inside update anime ");
        try {
            animeService.update(animeUpdateRequest);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Anime updated successfully!");
        } catch (AnimeNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<String> partialUpdateAnime(AnimePatchRequest animePatchRequest) {
        System.out.println("Inside partial update anime ");
        try {
            animeService.partialUpdate(animePatchRequest);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("Anime updated successfully!");
        } catch (AnimeNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @Override
    public ResponseEntity<Void> deleteAnime(Long id) {
        try {
            animeService.deleteAnime(id);
            return ResponseEntity.noContent().build();
        } catch (AnimeNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }
}