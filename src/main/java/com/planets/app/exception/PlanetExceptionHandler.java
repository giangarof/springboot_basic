package com.planets.app.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class PlanetExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<PlanetErrorResponse> handleException(PlanetNotFoundException exception) {
        PlanetErrorResponse planetErrorResponse = new PlanetErrorResponse(
                HttpStatus.NOT_FOUND.value(),
                exception.getMessage(),
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(planetErrorResponse, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<PlanetErrorResponse> handleException(Exception exception) {
        PlanetErrorResponse planetErrorResponse = new PlanetErrorResponse(
                HttpStatus.BAD_REQUEST.value(),
                "Invalid request",
                System.currentTimeMillis()
        );
        return new ResponseEntity<>(planetErrorResponse, HttpStatus.NOT_FOUND);
    }
}
