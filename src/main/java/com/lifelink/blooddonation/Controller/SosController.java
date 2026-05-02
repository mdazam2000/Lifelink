package com.lifelink.blooddonation.Controller;

import com.lifelink.blooddonation.Entity.SOS;
import com.lifelink.blooddonation.Service.SosService;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/sos")
public class SosController {

    @Autowired
    private SosService sosService;

    // Get all SOS messages
    @GetMapping
    public ResponseEntity<List<SOS>> getsos() {
        return ResponseEntity.ok(sosService.getsos());
    }

    // Insert a new SOS record
    @PostMapping
    public ResponseEntity<SOS> insertsos(@RequestBody SOS sos) {
        return ResponseEntity.ok(sosService.insertsos(sos));
    }

    // Send thank-you message from patient to donor
    @PostMapping("/sendThankYou")
    public ResponseEntity<String> sendThankYou(@RequestBody ThankYouRequest request) {
        String result = sosService.sendthankyou(
                request.getPatient_p_id(),
                request.getDonor_d_id(),
                request.getThankyou_msg()
              //  request.getMessage()



        );
        return ResponseEntity.ok(result);
    }

   @PostMapping("/sendEmergency")
    public ResponseEntity<String> sendemergency(@RequestBody EmergencyRequest emergencyRequest)
   {
      String result1=sosService.sendemergencymessage (

              emergencyRequest.getDonor_d_id(),
             emergencyRequest.getEmergency_msg(),
              emergencyRequest.getAdmin_id()

        );
      return ResponseEntity.ok(result1);
    }


}

    // Request body class
    @Data
    class ThankYouRequest {
        private Long patient_p_id;
        private Long donor_d_id;
        private String thankyou_msg;
       // private String message;

    }

   @Data
    class EmergencyRequest
    {
        private Long donor_d_id;
        private String emergency_msg;
        private Long admin_id;
    }

