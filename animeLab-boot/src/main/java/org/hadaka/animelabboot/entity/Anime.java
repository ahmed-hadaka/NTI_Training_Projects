package org.hadaka.animelabboot.entity;

import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;

@Entity
@Table(name = "animes")
@Getter
@Setter
@EqualsAndHashCode
@ToString
public class Anime {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Name is required")
        private String name;

        @Email(message = "Enter valid email")
        @NotBlank(message = "Email is required")
        private String email;
        @Lob
        @Nullable
        private byte[] photo;

        public Anime() {
        }

        public Anime(String name, String email, byte[] photo) {
                this.name = name;
                this.email = email;
                this.photo = photo;
        }
}
