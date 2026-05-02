package com.lifelink.blooddonation.Repository;

import com.lifelink.blooddonation.Entity.Medical;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface MedicalRepository extends JpaRepository<Medical,Long> {

      // tells Spring this is a DB repository
      List<Medical> findByDateBetween(LocalDateTime start, LocalDateTime end);

      @Query("SELECT COUNT(m) FROM Medical m")
      long countMedical();
}
