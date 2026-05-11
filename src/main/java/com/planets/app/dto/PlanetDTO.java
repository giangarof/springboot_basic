package com.planets.app.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public class PlanetDTO {

    @Size(min = 1, max = 25, message = "Name must be between 1-30 characters")
    private String name;

    @Min(value=1, message = "Gravity cannot be a negative number, nor 0")
    private double gravity;

    @Size(min = 1, max = 25, message = "Category must be between 1-30 characters")
    private String category;

    public PlanetDTO(String name, double gravity, String category) {
        this.name = name;
        this.gravity = gravity;
        this.category = category;
    }

    // SETTERS
    public void setName(String name) {
        this.name = name;
    }
    public void setGravity(double gravity) {
        this.gravity = gravity;
    }
    public void setCategory(String category) {
        this.category = category;
    }


    // GETTERS
    public String getName() {
        return name;
    }
    public double getGravity() {
        return gravity;
    }
    public String getCategory() {
        return category;
    }

}
