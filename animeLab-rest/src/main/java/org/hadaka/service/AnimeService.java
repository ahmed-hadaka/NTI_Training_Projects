package org.hadaka.service;

import jakarta.validation.Valid;
import org.hadaka.dto.AnimeRequestDTO;
import org.hadaka.dto.AnimeResponseDTO;
import org.hadaka.exception.AnimeNotFoundException;
import org.hadaka.entity.Anime;
import org.hadaka.mapper.AnimeMapper;
import org.hadaka.repository.AnimeRepository;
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
    public  void saveAnime(@Valid AnimeRequestDTO animeRequestDTO) {
        Anime anime = AnimeMapper.toEntity(animeRequestDTO);
        animeRepository.save(anime);
    }

    public AnimeResponseDTO getAnimeById(Long id) {
        Anime anime = animeRepository.findById(id).orElseThrow(()-> new AnimeNotFoundException(id));
        return AnimeMapper.toDTO(anime);
    }

    public List<AnimeResponseDTO> getAllAnimes() {
        List<Anime> animeList = animeRepository.findAll();
        return animeList.stream().map(anime -> AnimeMapper.toDTO(anime)).toList();
    }

    @Transactional
    public void deleteAnime(Long id) {
        Anime anime = animeRepository.findById(id).orElseThrow(()-> new AnimeNotFoundException(id));
        animeRepository.delete(anime);
    }

//    public void update(@Valid Anime anime) {
//        Anime anime = animeRepository.findById(an).orElseThrow(()-> new AnimeNotFoundException(0L));
//        animeRepository.update(anime);
//    }
}
