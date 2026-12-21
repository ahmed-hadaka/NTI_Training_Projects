package org.hadaka.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Component;

@Component
public class AnimeRequestDTO {

    @NotBlank(message = "name can not be blank")
    public String name;

    @NotBlank(message = "name can not be blank")
    @Email(message = "enter a valid email")
    public String email;

    public AnimeRequestDTO(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public AnimeRequestDTO() {
    }

    @Override
    public String toString() {
        return "AnimeRequestDTO{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

}
