package org.hadaka.animelabboot.service;


import com.example.demo.model.AnimePatchRequest;
import com.example.demo.model.AnimeRequest;
import com.example.demo.model.AnimeResponse;
import com.example.demo.model.AnimeUpdateRequest;
import jakarta.validation.Valid;
import org.hadaka.animelabboot.entity.Anime;
import org.hadaka.animelabboot.exception.AnimeNotFoundException;
import org.hadaka.animelabboot.repository.AnimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class AnimeService {

    private final AnimeRepository animeRepository;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    @Transactional
    public void saveAnime(@Valid AnimeRequest animeRequest, MultipartFile photoFile) throws IOException {
        byte[] photoBytes = (photoFile != null && !photoFile.isEmpty()) ? photoFile.getBytes() : null;
        Anime anime = new Anime(animeRequest.getName(), animeRequest.getEmail(), photoBytes);
        animeRepository.save(anime);
    }

    public AnimeResponse getAnimeById(Long id) throws AnimeNotFoundException {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new AnimeNotFoundException(id));
        return toResponse(anime);
    }

    public List<AnimeResponse> getAllAnimes(String keyword) {
        List<Anime> animeList;
        if (keyword != null && !keyword.isBlank()) {
            animeList = animeRepository.search(keyword);
        } else {
            animeList = animeRepository.findAll();
        }
        return animeList.stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional
    public void deleteAnime(Long id) throws AnimeNotFoundException {
        Anime anime = animeRepository.findById(id)
                .orElseThrow(() -> new AnimeNotFoundException(id));
        animeRepository.delete(anime);
    }

    @Transactional
    public void update(@Valid AnimeUpdateRequest request) throws AnimeNotFoundException {
        Anime existing = animeRepository.findById(request.getId())
                .orElseThrow(() -> new AnimeNotFoundException(request.getId()));

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhoto(request.getPhoto());

        animeRepository.save(existing);
    }

    @Transactional
    public void partialUpdate(@Valid AnimePatchRequest request) throws AnimeNotFoundException {
        Anime existing = animeRepository.findById(request.getId())
                .orElseThrow(() -> new AnimeNotFoundException(request.getId()));

        if (request.getName() != null) {
            existing.setName(request.getName());
        }
        if (request.getEmail() != null) {
            existing.setEmail(request.getEmail());
        }
        if (request.getPhoto() != null) {
            existing.setPhoto(request.getPhoto());
        }

        animeRepository.save(existing);
    }

    private AnimeResponse toResponse(Anime anime) {
        return new AnimeResponse()
                .id(anime.getId())
                .name(anime.getName())
                .email(anime.getEmail())
                .photo(anime.getPhoto());
    }
}