package com.lifelink.blooddonation.Repository;

import com.lifelink.blooddonation.Entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface DonorRepository extends JpaRepository<Donor,Long> {

    @Query("SELECT COUNT(d) FROM Donor d")
    long countDonors();
}
