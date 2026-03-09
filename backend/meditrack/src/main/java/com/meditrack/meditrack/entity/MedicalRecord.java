package com.meditrack.meditrack.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "medicalrecord")
public class MedicalRecord {

    @Id
    @Column(name = "record_id")
    private int record_id;

    @Column(name = "patient_id")
    private int patient_id;

    @Column(name = "diagnosis")
    private String diagnosis;

    @Column(name = "record_date")
    private LocalDate record_date;

    @Column(name = "treatment")
    private String treatment;

    public int getRecord_id() {
        return record_id;
    }

    public void setRecord_id(int record_id) {
        this.record_id = record_id;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
    }

    public LocalDate getRecord_date() {
        return record_date;
    }

    public void setRecord_date(LocalDate record_date) {
        this.record_date = record_date;
    }

    public String getTreatment() {
        return treatment;
    }

    public void setTreatment(String treatment) {
        this.treatment = treatment;
    }
}