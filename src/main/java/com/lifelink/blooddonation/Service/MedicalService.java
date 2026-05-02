package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Admin;
import com.lifelink.blooddonation.Entity.Medical;
import com.lifelink.blooddonation.Repository.AdminRepository;
import com.lifelink.blooddonation.Repository.MedicalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class MedicalService {

    @Autowired
    MedicalRepository medicalRepository;
    @Autowired
    AdminRepository adminRepository;

    public List<Medical> gethospital()
    {
        return medicalRepository.findAll();
    }

    // Insert new medical camp
    public Medical addMedicalCamp(Medical medical) {
        if (medical.getAdmin() != null && medical.getAdmin().getAdminId() != null) {
            Admin existingAdmin = adminRepository.findById(medical.getAdmin().getAdminId())
                    .orElseThrow(() -> new RuntimeException("Admin not found"));
            medical.setAdmin(existingAdmin);
        }
        return medicalRepository.save(medical);
    }

    public Medical updatemedical(long mId, Medical medical1)
    {
       Medical medical2=medicalRepository.findById(mId).orElse(null);
       medical2.setDate((medical1.getDate()));
      // medical2.setBlood_check(medical1.getBlood_check());
       medical2.setM_location(medical1.getM_location());
       medical2.setM_name(medical1.getM_name());
      return medicalRepository.save(medical2);
    }

    public Medical deletemedical(long mId)
    {
        Medical medical3=medicalRepository.findById(mId).orElse(null);
        if (medical3 != null)
        {
            medicalRepository.delete(medical3);
        }
        return medical3;
    }

}
