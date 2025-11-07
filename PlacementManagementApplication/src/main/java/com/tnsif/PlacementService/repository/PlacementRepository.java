package com.tnsif.PlacementService.repository;

import com.tnsif.PlacementService.entity.Placement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlacementRepository extends JpaRepository<Placement, Integer> {
    // JpaRepository already provides:
    // findAll(), findById(id), save(entity), deleteById(id) etc.
}
