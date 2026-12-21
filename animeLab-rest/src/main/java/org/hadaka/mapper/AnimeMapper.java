package org.hadaka.mapper;

import jakarta.validation.Valid;
import org.hadaka.dto.AnimeRequestDTO;
import org.hadaka.dto.AnimeResponseDTO;
import org.hadaka.entity.Anime;
import org.springframework.stereotype.Component;

@Component
public class AnimeMapper {
    public static AnimeResponseDTO toDTO(Anime anime) {
        return new AnimeResponseDTO(anime.getId(), anime.getName(), anime.getEmail());
    }

    public static Anime toEntity(@Valid AnimeRequestDTO animeRequestDTO) {
        return new Anime(animeRequestDTO.name,animeRequestDTO.email);
    }
}
