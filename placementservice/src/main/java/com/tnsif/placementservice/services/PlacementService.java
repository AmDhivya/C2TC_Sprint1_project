package com.tnsif.placementservice.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tnsif.placementservice.entities.Placement;
import com.tnsif.placementservice.repository.PlacementRepository;

@Service
public class PlacementService {

    @Autowired
    private PlacementRepository repo;

    // List all placements
    public List<Placement> listAll() {
        return repo.findAll();
    }

    // Get placement by ID
    public Placement getById(int id) {
        Optional<Placement> placement = repo.findById(id);
        return placement.orElse(null);
    }

    // Add new placement
    public Placement addPlacement(Placement placement) {
        return repo.save(placement);
    }

    // Update placement details
    public Placement updatePlacement(Placement placement) {
        return repo.save(placement);
    }

    // Delete placement by ID
    public void deletePlacement(int id) {
        repo.deleteById(id);
    }
}
