package com.lifelink.blooddonation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor
@Data

@Entity
public class Blood {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long b_id;
    private String blood_group;
    private String blood_quantity;


    @ManyToOne

    private Hospital hospital;

    @ManyToOne

    private Donor donor;

    @ManyToOne

    private Medical medical;

    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

}
