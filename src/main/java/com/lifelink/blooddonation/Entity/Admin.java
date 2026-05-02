package com.lifelink.blooddonation.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data

@AllArgsConstructor
@NoArgsConstructor

@Entity
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "admin_id") // DB column stays admin_id
    private Long adminId;
    private String admin_email;
    private long admin_pno;
    private String admin_password;
}
