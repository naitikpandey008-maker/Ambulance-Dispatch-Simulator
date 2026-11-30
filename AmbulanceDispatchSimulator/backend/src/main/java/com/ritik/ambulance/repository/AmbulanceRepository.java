package com.ritik.ambulance.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ritik.ambulance.model.Ambulance;

public interface AmbulanceRepository extends JpaRepository<Ambulance, Long> {
    List<Ambulance> findByStatusIgnoreCase(String status);
}
