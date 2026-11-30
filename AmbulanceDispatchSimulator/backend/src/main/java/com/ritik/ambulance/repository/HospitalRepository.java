package com.ritik.ambulance.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.ritik.ambulance.model.Hospital;

public interface HospitalRepository extends JpaRepository<Hospital, Long> {
    List<Hospital> findByActiveTrueAndAvailableBedsGreaterThan(int beds);
}
