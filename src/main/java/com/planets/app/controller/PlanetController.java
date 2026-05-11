package com.planets.app.controller;

import com.planets.app.entity.Planet;
import com.planets.app.dto.PlanetDTO;
import com.planets.app.exception.PlanetNotFoundException;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Tag(name="Planets api endpoints", description = "API operations")
@RestController
@RequestMapping("/api/planets")
public class PlanetController {


    // create array list and add objects
    private final List<Planet> planets =  new ArrayList<>();

    public PlanetController() {
        init();
    }

    private void init(){
        planets.addAll(List.of(
                new Planet(1,"mercury", 3.7, "terrestrial"),
                new Planet(2,"venus", 8.87, "terrestrial"),
                new Planet(3,"earth", 9.81, "terrestrial"),
                new Planet(4,"mars", 3.73, "terrestrial")
        ));
    }

    // Return all planets
    // Method: GET
    @Operation(summary="Get all planets", description = "Retrieve all planets")
    @GetMapping
    public List<Planet> getPlanets(){
        return planets;
    }

    // Add a new planet
    // Method: Post
    @Operation(summary="Create new planet", description = "Add new planet")
    @PostMapping
    public void addPlanet(@RequestBody PlanetDTO planetRequest){

        long id;

        if(planets.isEmpty()){
            id = 1;
        } else{
            id = planets.get(planets.size()-1).getId() + 1;
        }

        Planet planet = convertToPlanet(id, planetRequest);
        planets.add(planet);
//        planets.add(planet);
//        return ResponseEntity.ok(planet);
    }


    //    ****************
    //    ID parameter
    //    ****************


    //    ****************
    //    Description: Return one planet by id
    //    Endpoint: api/planet/id/{id}
    //    Method: GET
    //    ****************

    @Operation(summary="Get one planet", description = "Retrieve one planet by id")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/id/{id}")
    public Planet getPlanetById(@PathVariable @Min(1) long id){
        for(Planet planet : planets){
            if(planet.getId() == id){
                return planet;
            }
        }
        throw new PlanetNotFoundException("Planet with id " + id + " not found");

    }

    //    ****************
    //    Description: Update planet by ID
    //    Endpoint: api/planet/update/id/{id}
    //    Method: PUT
    //    ****************
    @Operation(summary="Update one planet", description = "Update one planet by id")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/update/id/{id}")
    public Planet updatePlanetById(@PathVariable @Min(1) long id, @Valid @RequestBody PlanetDTO planetRequest){
        for(int i = 0; i < planets.size(); i++){
            if(planets.get(i).getId() == id){
                Planet updatePlanet = convertToPlanet(id, planetRequest);
                planets.set(i,updatePlanet);
                return updatePlanet;
            }
        }
        throw new PlanetNotFoundException("Planet with id " + id + " not found");
    }

    //    ****************
    //    Description: Delete planet by ID
    //    Endpoint: api/planet/delete/id/{id}
    //    Method: DELETE
    //    ****************
    @Operation(summary="Delete one planet", description = "Delete one planet by id")
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping("/delete/id/{id}")
    public void deletePlanetById(@PathVariable @Min(1) long id){
        boolean deleted = planets.removeIf(planet -> planet.getId() == id);

        if(!deleted){
            throw new PlanetNotFoundException("Planet with id " + id + " not found");
        }

    }



    //    ****************
    //    Name parameter
    //    ****************


    //    ****************
    //    Description: Return one planet by name
    //    Endpoint: api/planet/{name}
    //    Method: Get
    //    ****************
    @Operation(summary="Get one planet", description = "Retrieve one planet by name")
    @GetMapping("/{name}")
    public Planet getPlanet(@PathVariable() String name){
        for(Planet planet : planets){
            if(planet.getName().equalsIgnoreCase(name)){
                return planet;
            }
        }
        throw new PlanetNotFoundException("Planet with name " + name + " not found");
    }

    //    ****************
    //    Description: Update planet by name
    //    Endpoint: api/planet/{name}
    //    Method: PUT
    //    ****************
    @Operation(summary="Update planet", description = "Update planet by name")
    @PutMapping("/{name}")
    public Planet updatePlanet(@PathVariable() String name, @Valid @RequestBody PlanetDTO planetRequest){
        for(int i = 0; i < planets.size(); i++){
            if(planets.get(i).getName().equals(name)){
                Planet planetUpdate = convertToPlanet(i, planetRequest);
                planets.set(i, planetUpdate);
                return planetUpdate;
            }
        }
        throw new PlanetNotFoundException("Planet with name " + name + " not found");

    }

    //    ****************
    //    Description: Delete planet by name
    //    Endpoint: api/planet/{name}
    //    Method: DELETE
    //    ****************
    @Operation(summary="remove planet", description = "Delete planet by name")
    @DeleteMapping("/{name}")
    public void deletePlanet(@PathVariable() String name){

        boolean removed = planets.removeIf(planet -> planet.getName().equals(name));

        if(!removed){
            throw new PlanetNotFoundException("Planet with name " + name + " not found");
        }


    }




    // convert the dto + id into an entity
    private Planet convertToPlanet(long id, PlanetDTO planet){
        return new Planet(
                id,
                planet.getName(),
                planet.getGravity(),
                planet.getCategory()
        );
    }



}
