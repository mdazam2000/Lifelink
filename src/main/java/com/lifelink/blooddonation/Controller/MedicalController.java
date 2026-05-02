package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.Medical;
import com.lifelink.blooddonation.Service.MedicalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/medical")
public class MedicalController {
    @Autowired
    MedicalService medicalService;

    @GetMapping
    public ResponseEntity<List<Medical>> getmedical()
    {
        return ResponseEntity.ok(medicalService.gethospital());
    }

    @PostMapping
    public Medical addCamp(@RequestBody Medical medical) {
        return medicalService.addMedicalCamp(medical);
    }

    @PutMapping("{m_id}")
    public ResponseEntity<Medical> updatemedical(@PathVariable long m_id, @RequestBody Medical medical1)
    {
        return ResponseEntity.ok(medicalService.updatemedical(m_id,medical1));
    }

    @DeleteMapping("{m_id}")
    public ResponseEntity<Medical> deletemedical(@PathVariable long m_id)
    {
        return ResponseEntity.ok(medicalService.deletemedical(m_id));
    }



}
