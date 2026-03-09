package com.meditrack.meditrack.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "labtest")
public class LabTest {

    @Id
    @Column(name = "test_id")
    private int test_id;

    @Column(name = "patient_id")
    private int patient_id;

    @Column(name = "test_name")
    private String test_name;

    @Column(name = "test_date")
    private LocalDate test_date;

    @Column(name = "result")
    private String result;

    public int getTest_id() {
        return test_id;
    }

    public void setTest_id(int test_id) {
        this.test_id = test_id;
    }

    public int getPatient_id() {
        return patient_id;
    }

    public void setPatient_id(int patient_id) {
        this.patient_id = patient_id;
    }

    public String getTest_name() {
        return test_name;
    }

    public void setTest_name(String test_name) {
        this.test_name = test_name;
    }

    public LocalDate getTest_date() {
        return test_date;
    }

    public void setTest_date(LocalDate test_date) {
        this.test_date = test_date;
    }

    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }
}