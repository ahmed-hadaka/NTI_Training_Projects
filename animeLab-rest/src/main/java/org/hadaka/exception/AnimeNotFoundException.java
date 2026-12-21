package org.hadaka.exception;

public class AnimeNotFoundException extends RuntimeException {

    public AnimeNotFoundException(Long id) {
        super("No anime with id " + id);
    }
}
