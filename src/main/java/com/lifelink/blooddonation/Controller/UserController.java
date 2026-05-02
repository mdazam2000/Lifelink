package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.User;
import com.lifelink.blooddonation.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/admin/{adminId}")
    public ResponseEntity<List<User>> getUsersByAdmin(@PathVariable Long adminId) {
        return ResponseEntity.ok(userService.getUsersByAdmin(adminId));
    }

    @PostMapping
    public ResponseEntity<User> insertuser(@RequestBody User user)
    {
        return ResponseEntity.ok(userService.insertuser(user));
    }

    @PutMapping("{u_id}")
    public ResponseEntity<User> updateuser(@PathVariable long u_id, @RequestBody User user1)
    {
        return ResponseEntity.ok(userService.updateuser(u_id,user1));
    }

    @DeleteMapping("{u_id}")
    public ResponseEntity<User> deleteuser(@PathVariable long u_id)
    {
        return ResponseEntity.ok(userService.deleteuser(u_id));
    }
}
