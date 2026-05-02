package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Patient;
import com.lifelink.blooddonation.Repository.DonorRepository;
import com.lifelink.blooddonation.Repository.MedicalRepository;
import com.lifelink.blooddonation.Repository.PatientRepository;
import com.lifelink.blooddonation.Repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    MedicalRepository medicalRepository;
    @Autowired
    DonorRepository donorRepository;
    @Autowired
    HospitalRepository hospitalRepository;

    public List<Patient> getpatient()
    {
        return patientRepository.findAll();
    }

    public Patient insertpatient(Patient patient) {
        if (patient.getDonor() != null) {
            patient.setDonor(
                    donorRepository.findById(patient.getDonor().getD_id()).orElse(null)
            );
        }

        if (patient.getMedical() != null) {
            patient.setMedical(
                    medicalRepository.findById(patient.getMedical().getM_id()).orElse(null)
            );
        }

        if (patient.getHospital() != null) {
            patient.setHospital(
                    hospitalRepository.findById(patient.getHospital().getH_id()).orElse(null)
            );
        }

        return patientRepository.save(patient);
    }

    public Patient updatepatient(long pId, Patient patient1)
    {
       Patient patient2= patientRepository.findById(pId).orElse(null);
       patient2.setDonor(patient1.getDonor());
      // patient2.setP_id(patient1.getP_id());
       return patientRepository.save(patient2);
    }

    public Patient deletepatient(long pId)
    {
        Patient patient3= patientRepository.findById(pId).orElse(null);
        if (patient3 != null)
        {
            patientRepository.delete(patient3);
        }
        return patient3;
    }
}
