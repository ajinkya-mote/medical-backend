package com.medical.controller;

import com.medical.entity.Medicine;
import com.medical.repository.MedicineRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/medicines")
@CrossOrigin(origins = "*")
public class MedicineController {

    private final MedicineRepository repo;

    public MedicineController(MedicineRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Medicine> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Medicine add(@RequestBody Medicine med) {
        return repo.save(med);
    }

    @PutMapping("/{id}")
    public Medicine update(@PathVariable Long id,
                           @RequestBody Medicine med) {
        med.setId(id);
        return repo.save(med);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
