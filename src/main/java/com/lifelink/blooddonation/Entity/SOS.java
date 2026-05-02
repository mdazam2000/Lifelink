
package com.lifelink.blooddonation.Entity;


import jakarta.persistence.*;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;


@AllArgsConstructor
@NoArgsConstructor
@Data

@Entity
public class SOS {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long s_id;

    @Column(name = "thankyou_msg", length = 500)
    private String thankyou_msg; // this will store thank-you message
    private String date;
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

    @ManyToOne
    private Donor donor;

    @ManyToOne
    private Patient patient;

    private boolean emergency; // true if it's donor sending emergency
    private String emergency_msg;
}
