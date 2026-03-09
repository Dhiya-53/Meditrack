package com.meditrack.meditrack.controller;

import com.meditrack.meditrack.entity.Doctor;
import com.meditrack.meditrack.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorRepository doctorRepository;

    @GetMapping
    public List<Doctor> getDoctors() {
        return doctorRepository.findAll();
    }
}