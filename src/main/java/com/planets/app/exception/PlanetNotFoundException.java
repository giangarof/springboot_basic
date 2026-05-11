package com.planets.app.exception;

public class PlanetNotFoundException extends RuntimeException {
    public PlanetNotFoundException(String message) {
        super(message);
    }

    public PlanetNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public PlanetNotFoundException(Throwable cause) {
        super(cause);
    }
}
