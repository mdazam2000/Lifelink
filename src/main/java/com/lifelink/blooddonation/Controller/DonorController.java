package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.Donor;
import com.lifelink.blooddonation.Service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/donor")
public class DonorController {

    @Autowired
    DonorService donorService;

    @GetMapping
    public ResponseEntity<List<Donor>> getdonor() {
        return ResponseEntity.ok(donorService.getdonor());
    }

    @PostMapping
    public ResponseEntity<Donor> insertdonor(@RequestBody Donor donor) {
        return ResponseEntity.ok(donorService.insertdonor(donor));
    }

    @PutMapping("{d_id}")
    public ResponseEntity<Donor> updatedonor(@PathVariable long d_id, @RequestBody Donor donor1) {
        return ResponseEntity.ok(donorService.updatedonor(d_id, donor1));
    }

    @DeleteMapping("{d_id}")
    public ResponseEntity<Donor> deletedonor(@PathVariable long d_id) {
        return ResponseEntity.ok(donorService.deletedonor(d_id));
    }
}
