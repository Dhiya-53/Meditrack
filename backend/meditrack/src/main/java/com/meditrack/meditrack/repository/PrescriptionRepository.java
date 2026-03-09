package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Integer> {
}