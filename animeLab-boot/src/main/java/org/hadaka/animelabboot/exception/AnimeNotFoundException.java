package org.hadaka.animelabboot.exception;

public class AnimeNotFoundException extends Exception {

    public AnimeNotFoundException(Long id) {
        super("No anime with id " + id);
    }
}
