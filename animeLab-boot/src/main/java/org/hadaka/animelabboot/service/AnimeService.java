package org.hadaka.animelabboot.service;

import jakarta.validation.Valid;

import org.hadaka.animelabboot.dto.AnimeRequestDTO;
import org.hadaka.animelabboot.dto.AnimeResponseDTO;
import org.hadaka.animelabboot.entity.Anime;
import org.hadaka.animelabboot.exception.AnimeNotFoundException;
import org.hadaka.animelabboot.mapper.AnimeMapper;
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
    public  void saveAnime(@Valid AnimeRequestDTO animeRequestDTO, MultipartFile photoFile) throws IOException {
        animeRequestDTO.setPhoto(photoFile.getBytes());
        Anime anime = AnimeMapper.toEntity(animeRequestDTO);
        animeRepository.save(anime);
    }

    public AnimeResponseDTO getAnimeById(Long id) throws AnimeNotFoundException {
        Anime anime = animeRepository.findById(id).orElseThrow(()-> new AnimeNotFoundException(id));
        return AnimeMapper.toDTO(anime);
    }

    public List<AnimeResponseDTO> getAllAnimes(String keyword) {
        List<Anime> animeList;
        if(keyword != null && !keyword.isBlank())
            animeList = animeRepository.search(keyword);
        else
            animeList = animeRepository.findAll();
        return animeList.stream().map(anime -> AnimeMapper.toDTO(anime)).toList();
    }

    @Transactional
    public void deleteAnime(Long id) throws AnimeNotFoundException {
        Anime anime = animeRepository.findById(id).orElseThrow(()-> new AnimeNotFoundException(id));
        animeRepository.delete(anime);
    }

    @Transactional
    public void update(@Valid Anime anime) throws AnimeNotFoundException {
       if(!animeRepository.existsById(anime.getId()) )
           throw new AnimeNotFoundException(0L);

        animeRepository.save(anime);
    }
}
