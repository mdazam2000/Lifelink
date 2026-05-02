package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Hospital;
import com.lifelink.blooddonation.Repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class HospitalService {
    
    @Autowired
    HospitalRepository hospitalRepository;
    
    public List<Hospital> gethospital() 
    {
        return hospitalRepository.findAll();
    }

    public Hospital inserthospital(Hospital hospital) 
    {
        return hospitalRepository.save(hospital);
    }

    public Hospital updatehospital(long hId,Hospital hos)
    {
       Hospital hospital2=hospitalRepository.findById(hId).orElse(null);
       hospital2.setHname(hos.getHname());
       hospital2.setMedical(hos.getMedical());
       hospital2.setHname(hos.getHname());
       hospital2.setAdmin(hos.getAdmin());
       hospital2.setH_id(hos.getH_id());
       return hospitalRepository.save(hospital2);
    }

    public Hospital deletehospital(long hId)
    {
        Hospital hospital3=hospitalRepository.findById(hId).orElse(null);
        if (hospital3 != null)
        {
            hospitalRepository.delete(hospital3);
        }
        return hospital3;
    }
}
