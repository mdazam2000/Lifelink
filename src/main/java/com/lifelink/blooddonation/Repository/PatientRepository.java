package com.lifelink.blooddonation.Repository;

import com.lifelink.blooddonation.Entity.Donor;
import com.lifelink.blooddonation.Entity.Patient;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Long>
{
    @Modifying
    @Transactional
    @Query("DELETE FROM Patient p WHERE p.donor.d_id = :dId")
    void deletePatientByDonorId(@Param("dId") long dId);
}
