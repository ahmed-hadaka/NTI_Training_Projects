package org.hadaka.animelabboot.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class AnimeResponseDTO {
    public AnimeResponseDTO() {
    }

    public AnimeResponseDTO(Long id, String name, String email, byte[] photo) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.photo = photo;
    }

    private Long id;

    private String name;

    private String email;

    private byte[] photo;
}
