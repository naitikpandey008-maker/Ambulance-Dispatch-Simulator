package com.ritik.ambulance.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ritik.ambulance.model.Emergency;

public interface EmergencyRepository extends JpaRepository<Emergency, Long> {
    List<Emergency> findAllByOrderByCreatedAtDesc();
}
