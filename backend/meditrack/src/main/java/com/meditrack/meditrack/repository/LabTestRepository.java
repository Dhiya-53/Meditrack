package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.LabTest;

public interface LabTestRepository extends JpaRepository<LabTest, Integer> {
}