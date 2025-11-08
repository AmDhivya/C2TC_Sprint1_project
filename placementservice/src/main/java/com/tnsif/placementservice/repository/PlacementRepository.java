package com.tnsif.placementservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.tnsif.placementservice.entities.Placement;

public interface PlacementRepository extends JpaRepository<Placement, Integer> {
    // All basic CRUD methods are available through JpaRepository
}
