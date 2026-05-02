package com.lifelink.blooddonation.Repository;

import com.lifelink.blooddonation.Entity.Blood;
import com.lifelink.blooddonation.Entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;

@Repository
public interface BloodRepository extends JpaRepository<Blood,Long>{
    @Modifying
    @Transactional
    @Query("Delete from Blood b where b.donor.d_id = :dId")
    void deleteBloodByDonorId(@Param("dId") long dId);
}
