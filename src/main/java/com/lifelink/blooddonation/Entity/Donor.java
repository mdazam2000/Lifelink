package com.lifelink.blooddonation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor

@Data

@Entity
public class Donor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long d_id;
    private String dname;
    private String dbloodgroup;
    private long dphoneno;
    private String blood_status;
    private String dmail;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "medical_id")
    private Medical medical;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_u_id", unique = true)
    private User user;

}
