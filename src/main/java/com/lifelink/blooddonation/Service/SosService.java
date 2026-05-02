package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Admin;
import com.lifelink.blooddonation.Entity.Donor;
import com.lifelink.blooddonation.Entity.Patient;
import com.lifelink.blooddonation.Entity.SOS;
import com.lifelink.blooddonation.Repository.AdminRepository;
import com.lifelink.blooddonation.Repository.DonorRepository;
import com.lifelink.blooddonation.Repository.PatientRepository;
import com.lifelink.blooddonation.Repository.SosRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
public class SosService {

    @Autowired
    private SosRepository sosRepository;
    @Autowired
    private DonorRepository donorRepository;
    @Autowired
    private PatientRepository patientRepository;
    @Autowired
    private JavaMailSender mailSender;
    @Autowired
    private AdminRepository adminRepository;

    public List<SOS> getsos()
    {
        return sosRepository.findAll();
    }

    public SOS insertsos(SOS sos)
    {
        return sosRepository.save(sos);
    }


    public String sendthankyou(Long patientId, Long donorId, String thankyou_msg)
    {
        try
        {
            //  Fetch donor & patient
            Donor donor = donorRepository.findById(donorId)
                    .orElseThrow(() -> new RuntimeException("Donor not found with id " + donorId));
            Patient patient = patientRepository.findById(patientId)
                    .orElseThrow(() -> new RuntimeException("Patient not found with id " + patientId));

            // Save to DB
            SOS sos = new SOS();
            sos.setDonor(donor);
            sos.setPatient(patient);
            sos.setThankyou_msg(thankyou_msg);
            sos.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            sosRepository.save(sos);

            //  Print to console
            System.out.println("💌 Thank you message from " + patient.getP_id() + " to " +
                    donor.getDname() + ": " + thankyou_msg);

               //  Send email to donor
            SimpleMailMessage email = new SimpleMailMessage();
            email.setFrom("lifelink.alerts@gmail.com");
            email.setSubject("Thank You Message from Patient ");
            email.setTo(donor.getDmail());
            email.setText("Dear " + donor.getDname() + ",\n\n"
                    + "I am the person who received your blood ❤ " + patient.getP_id() + ","
                    + thankyou_msg + "\n\nRegards,\n" +"P_id" + patient.getP_id());


            mailSender.send(email);

            return "Thank you message saved & email sent!";
        }
        catch (Exception e)
        {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }


   public String sendemergencymessage(Long donorDId, String emergencyMsg,Long adminId)
   {
       //Get donor by ID
        try
        {
            Donor donor = donorRepository.findById(donorDId)
                    .orElseThrow(() -> new RuntimeException("Donor ID is not found" + donorDId));
           Admin admin=adminRepository.findById(adminId).orElseThrow(()->new RuntimeException("Admin ID is not found"));
           // Create new SOS record
            SOS sos1 = new SOS();
            sos1.setDonor(donor);
            sos1.setAdmin(admin);
            sos1.setEmergency(true);
            sos1.setEmergency_msg(emergencyMsg);
            sos1.setDate(LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
            sosRepository.save(sos1);

            //to know donor has sent email to admin on console
            System.out.println("Emergency msg from donor"+donor.getDname()+donor.getD_id());

//Send email to admin with donor details
            SimpleMailMessage email = new SimpleMailMessage();
            //email.setTo(admin.getAdmin_email());// using admin email from DB
            email.setFrom("lifelink.alerts@gmail.com");
            email.setSubject(donor.getDname()+donor.getD_id());
            email.setTo(admin.getAdmin_email());
            email.setSubject("Emergency from donor: " + donor.getDname() + " (ID: " + donor.getD_id() + ")");
            email.setText(
                    "Emergency Alert!\n\n" +
                            "Donor Name: " + donor.getDname() + "\n" +
                            "Donor ID: " + donor.getD_id() + "\n\n" +
                            "Message:\n" + emergencyMsg
            );
            mailSender.send(email);
            return "Emergency message saved & admin notified!";
        }catch (Exception e)
        {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }

    }

}

