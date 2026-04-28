package com.connectapp.backend.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.connectapp.backend.model.Donation;

@Service
public class EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailService.class);

    private final JavaMailSender mailSender;
    private final String fromAddress;

    public EmailService(JavaMailSender mailSender,
                        @Value("${spring.mail.username:no-reply@connectapp.com}") String fromAddress) {
        this.mailSender = mailSender;
        this.fromAddress = fromAddress;
    }

    public void sendDonationConfirmation(String toEmail, Donation donation) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromAddress);
            message.setTo(toEmail);
            message.setSubject("Donation Confirmation - " + donation.getTitle());
            message.setText(buildDonationConfirmationBody(donation));
            mailSender.send(message);
            log.info("Donation confirmation email sent to {}", toEmail);
        } catch (MailException ex) {
            log.error("Failed to send donation confirmation email to {}", toEmail, ex);
        }
    }

    private String buildDonationConfirmationBody(Donation donation) {
        return new StringBuilder()
                .append("Hello ")
                .append(donation.getDonorName())
                .append(",\n\n")
                .append("Thank you for your donation! We have received your donation details below:\n\n")
                .append("Title: ").append(donation.getTitle()).append("\n")
                .append("Category: ").append(donation.getCategory()).append("\n")
                .append("Quantity: ").append(donation.getQuantity()).append("\n")
                .append("Location: ").append(donation.getLocation() == null ? "Not provided" : donation.getLocation()).append("\n")
                .append("Priority: ").append(donation.getPriority()).append("\n\n")
                .append("We appreciate your generosity and will keep you updated on the donation processing status.\n\n")
                .append("Best regards,\n")
                .append("The ConnectApp Team")
                .toString();
    }
}
