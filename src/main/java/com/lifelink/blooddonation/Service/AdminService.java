package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Admin;
import com.lifelink.blooddonation.Repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

  @Autowired
    AdminRepository adminRepository;

    public List<Admin> getadmin()
    {
      return adminRepository.findAll();
    }
  public Admin insertadmin(Admin admin) {
    return adminRepository.save(admin);
  }

}
