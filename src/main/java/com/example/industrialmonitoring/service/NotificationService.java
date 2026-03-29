package com.example.industrialmonitoring.service;

import com.example.industrialmonitoring.domain.Alert;
import com.example.industrialmonitoring.repository.AppUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private static final Logger LOGGER = LoggerFactory.getLogger(NotificationService.class);

    private final JavaMailSender javaMailSender;
    private final AppUserRepository appUserRepository;

    @Value("${app.notifications.email-enabled:false}")
    private boolean emailEnabled;

    @Value("${app.notifications.from-address:no-reply@industrial-monitoring.local}")
    private String fromAddress;

    public NotificationService(JavaMailSender javaMailSender, AppUserRepository appUserRepository) {
        this.javaMailSender = javaMailSender;
        this.appUserRepository = appUserRepository;
    }

    public void notifyAlertCreated(Alert alert) {
        List<String> recipients = appUserRepository.findAll().stream()
                .map(user -> user.getEmail())
                .distinct()
                .toList();

        String subject = "Industrial Alert: " + alert.getSeverity() + " - " + alert.getEquipment().getEquipmentId();
        String body = "Alert Type: " + alert.getAlertType() + "\n"
                + "Equipment: " + alert.getEquipment().getEquipmentId() + "\n"
                + "Message: " + alert.getMessage() + "\n"
                + "Status: " + alert.getStatus();

        if (!emailEnabled || recipients.isEmpty()) {
            LOGGER.info("Email notifications disabled or no recipients configured. Alert notification payload: {} | {}", subject, body);
            return;
        }

        SimpleMailMessage mailMessage = new SimpleMailMessage();
        mailMessage.setFrom(fromAddress);
        mailMessage.setTo(recipients.toArray(String[]::new));
        mailMessage.setSubject(subject);
        mailMessage.setText(body);
        javaMailSender.send(mailMessage);
    }
}
