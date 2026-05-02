package com.lifelink.blooddonation.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor @AllArgsConstructor
@Data

@Entity
public class Medical {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long m_id;
   // private String m_date;
    private String m_location;
    private LocalDateTime date;
    private String m_name;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name = "admin_id", referencedColumnName = "admin_id")
    private Admin admin;


}
