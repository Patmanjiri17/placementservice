package com.tnsif.placementservice.service;

import com.tnsif.placementservice.entity.Placement;
//import com.tnsif.placementservice.repository.PlacementRepository;
import com.tnsif.placementservice.repository.Placementrepository;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class Placementservice {

    private final Placementrepository placementRepository;

    public Placementservice(Placementrepository placementRepository) {
        this.placementRepository = placementRepository;
    }

    public List<Placement> getAllPlacements() {
        return placementRepository.findAll();
    }

    public Placement addPlacement(Placement placement) {
        return placementRepository.save(placement);
    }

    public void deletePlacement(Long id) {
        placementRepository.deleteById(id);
    }
}