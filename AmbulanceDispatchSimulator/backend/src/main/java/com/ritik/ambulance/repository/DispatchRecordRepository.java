package com.ritik.ambulance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ritik.ambulance.model.DispatchRecord;

public interface DispatchRecordRepository extends JpaRepository<DispatchRecord, Long> {}
