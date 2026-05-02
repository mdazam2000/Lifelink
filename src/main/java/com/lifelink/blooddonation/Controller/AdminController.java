package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.Admin;
import com.lifelink.blooddonation.Service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/admin")
@RestController
public class AdminController {

    @Autowired
    AdminService adminService;
    //GET all admins
    @GetMapping
    public ResponseEntity<List<Admin>> getadmin()
    {

        return ResponseEntity.ok(adminService.getadmin());
    }
    @PostMapping
    public ResponseEntity<Admin> insertadmin(@RequestBody Admin admin) {
        return ResponseEntity.ok(adminService.insertadmin(admin));
    }

}
