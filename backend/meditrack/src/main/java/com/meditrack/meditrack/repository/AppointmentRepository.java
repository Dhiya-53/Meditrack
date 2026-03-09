package com.meditrack.meditrack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.meditrack.meditrack.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
}