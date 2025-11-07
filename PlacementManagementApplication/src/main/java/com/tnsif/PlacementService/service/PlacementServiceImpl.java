package com.tnsif.PlacementService.service;

import com.tnsif.PlacementService.entity.Placement;
import com.tnsif.PlacementService.repository.PlacementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PlacementServiceImpl implements PlacementService {

    @Autowired
    private PlacementRepository placementRepository;

    @Override
    public List<Placement> listAll() {
        return placementRepository.findAll();
    }

    @Override
    public Optional<Placement> getById(int id) {
        return placementRepository.findById(id);
    }

    @Override
    public Placement addPlacement(Placement placement) {
        // save handles insert & update; ensure id not conflicting in DB
        return placementRepository.save(placement);
    }

    @Override
    public Placement updatePlacement(int id, Placement placement) {
        Optional<Placement> existingOpt = placementRepository.findById(id);
        if (existingOpt.isPresent()) {
            Placement existing = existingOpt.get();
            existing.setCompanyName(placement.getCompanyName());
            existing.setRole(placement.getRole());
            existing.setPackageOffered(placement.getPackageOffered());
            existing.setQualification(placement.getQualification());
            existing.setDateOfDrive(placement.getDateOfDrive());
            existing.setLocation(placement.getLocation());
            // keep existing.primary key as id (or set if required)
            return placementRepository.save(existing);
        } else {
            // if not exists, create new with given id (optional)
            placement.setPlacementId(id);
            return placementRepository.save(placement);
        }
    }

    @Override
    public void deletePlacement(int id) {
        placementRepository.deleteById(id);
    }
}
