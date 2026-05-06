package com.planets.app.controller;

import com.planets.app.entity.Planet;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/planets")
public class PlanetController {


    // create array list and add objects
    private final List<Planet> planets =  new ArrayList<>();
    public PlanetController() {init();}

    private void init(){
        planets.addAll(List.of(
                new Planet("mercury", 3.7, "terrestrial"),
                new Planet("venus", 8.87, "terrestrial"),
                new Planet("earth", 9.81, "terrestrial"),
                new Planet("mars", 3.73, "terrestrial")
        ));
    }

    // Return all planets
    // Method: GET
    @GetMapping
    public List<Planet> getPlanets(){
        return planets;
    }

    // Return one planet by name
    // Method: Get
    @GetMapping("/{name}")
    public ResponseEntity<Planet> getPlanet(@PathVariable() String name){
        for(Planet planet : planets){
            if(planet.getName().equalsIgnoreCase(name)){
                return ResponseEntity.ok(planet);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // Update one planet by name
    // Method: Put
    @PutMapping("/{name}")
    public ResponseEntity<Planet> updatePlanet(@PathVariable() String name, @RequestBody Planet planetUpdate){
        for(int i = 0; i < planets.size(); i++){
            if(planets.get(i).getName().equals(name)){
                planets.set(i, planetUpdate);
                return ResponseEntity.ok(planets.get(i));
            }
        }
        return ResponseEntity.notFound().build();

    }

    // Add a new planet
    // Method: Post
    @PostMapping
    public ResponseEntity<Planet> addPlanet(@RequestBody Planet planet){
        planets.add(planet);
        return ResponseEntity.ok(planet);
    }

    // Delete by name
    // Method: Post
    @DeleteMapping("/{name}")
    public ResponseEntity<Planet> deletePlanet(@PathVariable() String name){

        boolean removed = planets.removeIf(planet -> planet.getName().equals(name));

        if(removed){
            return ResponseEntity.ok().build();
        }else{
            return ResponseEntity.notFound().build();
        }


    }
}
