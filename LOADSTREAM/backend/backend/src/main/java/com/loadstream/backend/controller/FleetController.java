package com.loadstream.backend.controller;

import com.loadstream.backend.model.Fleet;
import com.loadstream.backend.repository.FleetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/fleet")
@CrossOrigin(origins = "*") 
public class FleetController {

    @Autowired
    private FleetRepository fleetRepository;

    @PostMapping("/register")
    public ResponseEntity<Fleet> registerFleet(@RequestBody Fleet fleet) {
        return ResponseEntity.ok(fleetRepository.save(fleet));
    }

    @GetMapping("/all")
    public List<Fleet> getAllFleet() {
        return fleetRepository.findAllByOrderByCreatedAtDesc();
    }

    // --- ADDED METHOD TO FIX THE BOOKING ERROR ---
    @GetMapping("/{id}")
    public ResponseEntity<Fleet> getFleetById(@PathVariable Long id) {
        return fleetRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteFleet(@PathVariable Long id) {
        fleetRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}