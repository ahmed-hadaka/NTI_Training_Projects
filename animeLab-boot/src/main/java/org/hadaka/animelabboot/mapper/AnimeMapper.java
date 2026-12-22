package org.hadaka.animelabboot.mapper;

import jakarta.validation.Valid;

import org.hadaka.animelabboot.dto.AnimeRequestDTO;
import org.hadaka.animelabboot.dto.AnimeResponseDTO;
import org.hadaka.animelabboot.entity.Anime;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AnimeMapper {
    public static AnimeResponseDTO toDTO(Anime anime) {
        return new AnimeResponseDTO(anime.getId(), anime.getName(), anime.getEmail(), anime.getPhoto());
    }

    public static Anime toEntity(@Valid AnimeRequestDTO animeRequestDTO) throws IOException {

        return new Anime(animeRequestDTO.getName(),animeRequestDTO.getEmail(),animeRequestDTO.getPhoto());
    }
}
