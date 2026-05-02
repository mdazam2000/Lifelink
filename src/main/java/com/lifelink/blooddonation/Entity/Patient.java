package com.lifelink.blooddonation.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor @NoArgsConstructor
@Data

@Entity
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long p_id;
    private String req_blood;
    private String pname;
    @ManyToOne
    @JsonIgnoreProperties({"patients"})   // prevent infinite loop
    private Donor donor;

    @ManyToOne
    @JsonIgnoreProperties({"patients"})   // prevent infinite loop
    private Medical medical;

    @ManyToOne
    @JsonIgnoreProperties({"patients"})   // prevent infinite loop
private Hospital hospital;
}
