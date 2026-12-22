package org.hadaka.animelabboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.io.IOException;

// handle any specified exception from across any layer(controller, service, repo)
@RestControllerAdvice
public class ErrorHandler {

    @ExceptionHandler(AnimeNotFoundException.class)
    public ProblemDetail notFound(AnimeNotFoundException ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND, "Anime Not Found: "+ex.getMessage());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ProblemDetail notValidFormate(HttpMessageNotReadableException ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Error in Request Formate: "+ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail argumentNotValid(MethodArgumentNotValidException ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "Arguments Not Valid: "+ex.getMessage());
    }

    @ExceptionHandler(IOException.class)
    public ProblemDetail ioException(IOException ex) {
        return ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST, "I/O Related Exception: "+ex.getMessage());
    }
}
