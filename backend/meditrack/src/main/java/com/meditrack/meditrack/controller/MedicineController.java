package com.meditrack.meditrack.controller;

import com.meditrack.meditrack.entity.Medicine;
import com.meditrack.meditrack.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    @Autowired
    private MedicineRepository medicineRepository;

    // Get all medicines
    @GetMapping
    public List<Medicine> getAllMedicines() {
        return medicineRepository.findAll();
    }

    // Get medicine by ID
    @GetMapping("/{id}")
    public Medicine getMedicineById(@PathVariable Integer id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with id " + id));
    }

    // Search medicines by name
    @GetMapping("/search")
    public List<Medicine> getMedicinesByName(@RequestParam String name) {
        return medicineRepository.findByNameContainingIgnoreCase(name);
    }

    // Add a new medicine (track createdBy)
    @PostMapping
    public Medicine addMedicine(@RequestBody Medicine medicine, @RequestParam String createdBy) {
        medicine.setCreatedBy(createdBy);
        return medicineRepository.save(medicine);
    }

    // Update a medicine (track updatedBy)
    @PutMapping("/{id}")
    public Medicine updateMedicine(@PathVariable Integer id,
                                   @RequestBody Medicine medicineDetails,
                                   @RequestParam String updatedBy) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with id " + id));

        medicine.setName(medicineDetails.getName());
        medicine.setDescription(medicineDetails.getDescription());
        medicine.setPrice(medicineDetails.getPrice());
        medicine.setUpdatedBy(updatedBy);

        return medicineRepository.save(medicine);
    }

    // Soft delete a medicine (track deletedBy)
    @DeleteMapping("/{id}")
    public String deleteMedicine(@PathVariable Integer id,
                                 @RequestParam String deletedBy) {
        Medicine medicine = medicineRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Medicine not found with id " + id));

        medicine.setDeletedBy(deletedBy);
        medicineRepository.save(medicine); // save deletedBy info
        // Optionally: actually delete after saving
        // medicineRepository.deleteById(id);

        return "Medicine marked as deleted by " + deletedBy;
    }
}