package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {
}
