package org.hadaka.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

import java.util.Objects;

@Entity
@Table(name = "animes")
public class Anime {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @NotBlank(message = "Name is required")
        private String name;

        @Email(message = "Enter valid email")
        @NotBlank(message = "Email is required")
        private String email;

        public Anime() {
        }

        public Anime(Long id, String name, String email) {
                this.id = id;
                this.name = name;
                this.email = email;
        }

        public Long getId() {
                return id;
        }

        public void setId(Long id) {
                this.id = id;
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

        @Override
        public boolean equals(Object o) {
                if (this == o) return true;
                if (!(o instanceof Anime other)) return false;
                return id != null && Objects.equals(id, other.id);
        }

        @Override
        public int hashCode() {
                return getClass().hashCode();
        }

        @Override
        public String toString() {
                return "Anime{" +
                        "id=" + id +
                        ", name='" + name + '\'' +
                        ", email='" + email + '\'' +
                        '}';
        }
}
