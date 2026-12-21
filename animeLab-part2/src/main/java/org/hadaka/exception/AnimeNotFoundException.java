package org.hadaka.exception;

/** LESSON 5: a normal exception. It knows nothing about HTTP. */
public class AnimeNotFoundException extends RuntimeException {

    public AnimeNotFoundException(Long id) {
        super("No anime with id " + id);
    }
}
