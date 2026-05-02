package com.lifelink.blooddonation.Service;

import com.lifelink.blooddonation.Entity.Medical;
import com.lifelink.blooddonation.Entity.User;
import com.lifelink.blooddonation.Repository.MedicalRepository;
import com.lifelink.blooddonation.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class NotificationService {

    @Autowired
    private MedicalRepository medicalRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailNotification3daysService emailNotification3daysService;

    private final List<Map<String, Object>> sentEmailLogs = new ArrayList<>();

    // Default settings
    private int daysBefore = 3;
    private int hour = 9;
    private int minute = 0;

    // Runs every minute, sends email if time matches
    @Scheduled(cron = "0 * * * * ?")
    public void sendCampReminders() {
        LocalDateTime now = LocalDateTime.now();

        if(now.getHour() == hour && now.getMinute() == minute) {
            LocalDate targetDate = LocalDate.now().plusDays(daysBefore);
            LocalDateTime start = targetDate.atStartOfDay();
            LocalDateTime end = targetDate.atTime(23, 59, 59);

            List<Medical> camps = medicalRepository.findByDateBetween(start, end);

            for(Medical camp : camps) {
                List<User> users = userRepository.findAllByAdmin_AdminId(camp.getAdmin().getAdminId());
                System.out.println("Reminder: Medical camp on " + camp.getDate() + " at " + camp.getM_location());
                for(User user : users) {
                    String email = user.getEmail();
                    if(email == null || email.trim().isEmpty()) continue;

                    try {
                        emailNotification3daysService.SendEmail(
                                email,
                                "Medical Camp Reminder",
                                "Hi " + user.getU_name() + ",\nReminder: Medical camp on " + camp.getDate() + " at " + camp.getM_location()
                        );
                        System.out.println("✅ Email sent to: " + email);
                        Map<String, Object> log = new HashMap<>();
                        log.put("recipientName", user.getU_name());
                        log.put("recipientEmail", email);
                        log.put("subject", "Medical Camp Reminder");
                        log.put("camp", camp.getM_location());
                        log.put("sentAt", LocalDateTime.now().toString());
                        sentEmailLogs.add(log);
                        System.out.println("📌 Email log saved");
                    } catch(Exception e) {
                        System.out.println("Failed to send: " + email + " | " + e.getMessage());
                    }
                }
            }
        }
    }

    public void updateSettings(int days, int hour, int minute) {
        this.daysBefore = days;
        this.hour = hour;
        this.minute = minute;
        System.out.println("Settings updated: " + daysBefore + " days, " + hour + ":" + minute);
    }

    public Map<String, Object> getSettings() {
        Map<String, Object> settings = new HashMap<>();
        settings.put("daysBefore", daysBefore);
        settings.put("hour", hour);
        settings.put("minute", minute);
        return settings;
    }

    public List<Map<String, Object>> getSentEmailLogs() {
        return sentEmailLogs;
    }
}
