package com.tnsif.PlacementService.controller;

import com.tnsif.PlacementService.entity.Placement;
import com.tnsif.PlacementService.service.PlacementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/placements")
public class PlacementController {

    @Autowired
    private PlacementService placementService;

    // GET /api/placements
    @GetMapping
    public ResponseEntity<List<Placement>> getAllPlacements() {
        List<Placement> list = placementService.listAll();
        return ResponseEntity.ok(list);
    }

    // GET /api/placements/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Placement> getPlacementById(@PathVariable int id) {
        Optional<Placement> opt = placementService.getById(id);
        return opt.map(ResponseEntity::ok)
                  .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST /api/placements
    @PostMapping
    public ResponseEntity<Placement> createPlacement(@RequestBody Placement placement) {
        Placement saved = placementService.addPlacement(placement);
        return ResponseEntity.status(201).body(saved);
    }

    // PUT /api/placements/{id}
    @PutMapping("/{id}")
    public ResponseEntity<Placement> updatePlacement(@PathVariable int id, @RequestBody Placement placement) {
        Placement updated = placementService.updatePlacement(id, placement);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/placements/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlacement(@PathVariable int id) {
        placementService.deletePlacement(id);
        return ResponseEntity.noContent().build();
    }
}

