package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.Hospital;
import com.lifelink.blooddonation.Service.HospitalService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/hospital")
public class HospitalController {

    @Autowired
    HospitalService hospitalService;

    @GetMapping
    public ResponseEntity<List<Hospital>> gethospital()
    {
        return ResponseEntity.ok(hospitalService.gethospital());
    }

    @PostMapping
    public ResponseEntity<Hospital> inserthospital(@RequestBody Hospital hospital)
    {
        return ResponseEntity.ok(hospitalService.inserthospital(hospital));
    }

    @PutMapping("{h_id}")
    public ResponseEntity<Hospital> updatehospital(@PathVariable long h_id, @RequestBody Hospital hospital)
    {
        return ResponseEntity.ok(hospitalService.updatehospital(h_id,hospital));
    }

    @DeleteMapping("{h_id}")
    public ResponseEntity<Hospital> deletehospital(@PathVariable long h_id)
    {
        return ResponseEntity.ok(hospitalService.deletehospital(h_id));
    }



}
