package com.planets.app.entity;

public class Planet {

    private long id;
    private String name;
    private double gravity;
    private String category;

    public Planet(long id, String name, double gravity, String category) {
        this.id = id;
        this.name = name;
        this.gravity = gravity;
        this.category = category;
    }

    // getters
    public long getId() {
        return id;
    }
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
    public void setId(long id) {
        this.id = id;
    }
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
