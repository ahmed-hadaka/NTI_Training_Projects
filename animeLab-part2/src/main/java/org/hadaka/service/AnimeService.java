package org.hadaka.service;

import jakarta.validation.Valid;
import org.hadaka.exception.AnimeNotFoundException;
import org.hadaka.model.Anime;
import org.hadaka.model.AnimeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AnimeService {

    private final AnimeRepository animeRepository;

    public AnimeService(AnimeRepository animeRepository) {
        this.animeRepository = animeRepository;
    }

    @Transactional
    public  void saveAnime(@Valid Anime anime) {
        animeRepository.save(anime);
    }

    public Anime getAnimeById(Long id) {
        return animeRepository.findById(id).orElseThrow(()-> new AnimeNotFoundException(id));
    }

    public List<Anime> getAllAnimes() {
        return animeRepository.findAll();
    }

    @Transactional
    public void deleteAnime(Long id) {
        Anime anime = getAnimeById(id);
        animeRepository.delete(anime);
    }
}
