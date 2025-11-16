package com.tnsif.placementservice.controller;

import com.tnsif.placementservice.entity.Placement;
//import com.tnsif.placementservice.service.PlacementService;
import com.tnsif.placementservice.service.Placementservice;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/placements")
public class Placementcontroller {

    private final Placementservice placementService;

    public Placementcontroller(Placementservice placementService) {
        this.placementService = placementService;
    }

    @GetMapping
    public List<Placement> getAllPlacements() {
        return placementService.getAllPlacements();
    }

    @PostMapping
    public Placement addPlacement(@RequestBody Placement placement) {
        return placementService.addPlacement(placement);
    }

    @DeleteMapping("/{id}")
    public void deletePlacement(@PathVariable Long id) {
        placementService.deletePlacement(id);
    }
}