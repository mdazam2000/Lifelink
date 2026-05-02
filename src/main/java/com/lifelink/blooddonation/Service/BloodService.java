package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Blood;
import com.lifelink.blooddonation.Repository.BloodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodService {
    
    @Autowired
    BloodRepository bloodRepository;

    public List<Blood> getblood()
    {
        return bloodRepository.findAll();
    }

    public Blood insertblood(Blood blood)
    {
        return bloodRepository.save(blood);
    }

    public Blood updateblood(long bId, Blood blood1)
    {
        Blood blood2 = bloodRepository.findById(bId).orElse(null);
        if (blood2 != null) {
            blood2.setBlood_group(blood1.getBlood_group());
            blood2.setBlood_quantity(blood1.getBlood_quantity());
            blood2.setHospital(blood1.getHospital());
            blood2.setDonor(blood1.getDonor());
            blood2.setMedical(blood1.getMedical());
            blood2.setAdmin(blood1.getAdmin());
            return bloodRepository.save(blood2);
        }
        return null;
    }


    public Blood deleteblood(long bId)
    {
        Blood blood3=bloodRepository.findById(bId).orElse(null);
        if (blood3 != null)
        {
            bloodRepository.delete(blood3);
        }
        return blood3;
    }
}
