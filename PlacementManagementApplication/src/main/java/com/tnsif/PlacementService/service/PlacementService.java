package com.tnsif.PlacementService.service;

import com.tnsif.PlacementService.entity.Placement;
import java.util.List;
import java.util.Optional;

public interface PlacementService {
    List<Placement> listAll();
    Optional<Placement> getById(int id);
    Placement addPlacement(Placement placement);
    Placement updatePlacement(int id, Placement placement);
    void deletePlacement(int id);
}

