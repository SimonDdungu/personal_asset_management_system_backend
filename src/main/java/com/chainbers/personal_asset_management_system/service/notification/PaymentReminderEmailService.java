package com.chainbers.personal_asset_management_system.service.notification;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class PaymentReminderEmailService {
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String senderAddress;

    public void send(LiabilityPaymentSchedule schedule, LocalDate dueDate) {
        var liability = schedule.getLiability();
        var user = liability.getUser();
        String amount = liability.getCurrency().getCurrencyCode() + " " + schedule.getInstalmentAmount();

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom(senderAddress);
        message.setTo(user.getEmail());
        message.setSubject("Payment reminder: " + liability.getName());
        message.setText("""
                Hello %s,

                This is a reminder that your payment of %s to %s is due on %s.

                Liability: %s
                """.formatted(
                user.getFirstName(),
                amount,
                liability.getCreditor(),
                dueDate,
                liability.getName()));
        mailSender.send(message);
    }
}
