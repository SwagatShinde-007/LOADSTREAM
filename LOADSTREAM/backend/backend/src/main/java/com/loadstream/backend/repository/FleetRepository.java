package com.loadstream.backend.repository;

import com.loadstream.backend.model.Fleet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FleetRepository extends JpaRepository<Fleet, Long> {
    // Sorts the fleet list so the latest registration appears at the top
    List<Fleet> findAllByOrderByCreatedAtDesc();
}