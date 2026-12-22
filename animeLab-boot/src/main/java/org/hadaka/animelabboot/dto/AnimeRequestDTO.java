package org.hadaka.animelabboot.dto;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class AnimeRequestDTO {

    @NotBlank(message = "name can not be blank")
    private String name;

    @NotBlank(message = "name can not be blank")
    @Email(message = "enter a valid email")
    private String email;

    @Nullable
    private byte[] photo;

    public AnimeRequestDTO(String name, String email, byte[] photo) {
        this.name = name;
        this.email = email;
        this.photo = photo;
    }

    public AnimeRequestDTO() {
    }

}
