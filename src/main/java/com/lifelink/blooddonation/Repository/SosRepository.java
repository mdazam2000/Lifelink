package com.lifelink.blooddonation.Repository;
//package com.Blood.Donation.Project.Blood.Donation.Repository;

import com.lifelink.blooddonation.Entity.Donor;
import com.lifelink.blooddonation.Entity.SOS;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SosRepository extends JpaRepository<SOS,Long>
{
    @Modifying
    @Transactional
    @Query("DELETE FROM SOS s WHERE s.donor.d_id = :dId")
    void deleteSosByDonorId(@Param("dId") long dId);
}
