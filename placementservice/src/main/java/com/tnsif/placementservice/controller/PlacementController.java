package com.tnsif.placementservice.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.tnsif.placementservice.entities.Placement;
import com.tnsif.placementservice.services.PlacementService;

@RestController
@RequestMapping("/placement")
public class PlacementController {

    @Autowired
    private PlacementService service;

    // Get all placements
    @GetMapping("/getAll")
    public List<Placement> getAllPlacements() {
        return service.listAll();
    }

    // Get by ID
    @GetMapping("/{id}")
    public Placement getPlacement(@PathVariable int id) {
        return service.getById(id);
    }

    // Add new placement
    @PostMapping("/add")
    public Placement addPlacement(@RequestBody Placement placement) {
        return service.addPlacement(placement);
    }

    // Update placement
    @PutMapping("/update")
    public Placement updatePlacement(@RequestBody Placement placement) {
        return service.updatePlacement(placement);
    }

    // Delete placement
    @DeleteMapping("/delete/{id}")
    public String deletePlacement(@PathVariable int id) {
        service.deletePlacement(id);
        return "Placement deleted successfully with ID: " + id;
    }
}