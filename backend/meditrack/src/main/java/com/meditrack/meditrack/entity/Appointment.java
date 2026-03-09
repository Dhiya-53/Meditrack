package com.meditrack.meditrack.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "appointment")
public class Appointment {

    @Id
    @Column(name = "appointment_id")
    private int appointment_id;

    @Column(name = "patient_id")
    private int patient_id;

    @Column(name = "doctor_id")
    private int doctor_id;

    @Column(name = "appointment_date")
    private String appointment_date;

    @Column(name = "appointment_time")
    private String appointment_time;

    @Column(name = "status")
    private String status;

    // getters and setters
}