package org.hadaka.exceptions;

/** LESSON 5: a normal exception. It knows nothing about HTTP. */
public class AnimeNotFoundException extends RuntimeException {

    public AnimeNotFoundException(int id) {
        super("No anime with id " + id);
    }
}
