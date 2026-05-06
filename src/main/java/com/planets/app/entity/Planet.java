package com.planets.app.entity;

public class Planet {

    private String name;
    private double gravity;
    private String category;

    public Planet(String name, double gravity, String category) {
        this.name = name;
        this.gravity = gravity;
        this.category = category;
    }

    // getters
    public String getName() {
        return name;
    }
    public double getGravity() {
        return gravity;
    }
    public String getCategory() {
        return category;
    }

    // setters
    public void setName(String name) {
        this.name = name;
    }
    public void setGravity(double gravity) {
        this.gravity = gravity;
    }
    public void setCategory(String category) {
        this.category = category;
    }


}
