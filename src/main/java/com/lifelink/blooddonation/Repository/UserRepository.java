package com.lifelink.blooddonation.Repository;

import com.lifelink.blooddonation.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long>
{
    List<User> findAllByAdmin_AdminId(Long adminId);

    @Query("SELECT COUNT(u) FROM User u")
    long countUsers();
}


