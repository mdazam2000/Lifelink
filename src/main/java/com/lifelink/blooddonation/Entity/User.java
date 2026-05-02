package com.lifelink.blooddonation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor @NoArgsConstructor

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long u_id;
    private String u_name;
    private String u_phoneno;
    private String u_bloodgroup;
    private String password;
    private String email;


    @ManyToOne
    @JoinColumn(name = "admin_id", referencedColumnName = "admin_id")
    private Admin admin;


    // relation to Admin entity @JoinColumn(name = "admin_id")

}
