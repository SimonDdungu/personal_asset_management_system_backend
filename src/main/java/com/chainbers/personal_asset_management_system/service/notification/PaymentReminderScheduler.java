package com.chainbers.personal_asset_management_system.service.notification;

import com.chainbers.personal_asset_management_system.entity.liability.LiabilityPaymentSchedule;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentRepository;
import com.chainbers.personal_asset_management_system.repository.liability.LiabilityPaymentScheduleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;

@Slf4j
@Component
@RequiredArgsConstructor
@ConditionalOnProperty(prefix = "app.notifications.payment-reminders", name = "enabled", havingValue = "true")
public class PaymentReminderScheduler {
    private static final String RELATED_ENTITY_TYPE = "LIABILITY_PAYMENT_SCHEDULE";

    private final LiabilityPaymentScheduleRepository scheduleRepository;
    private final LiabilityPaymentRepository paymentRepository;
    private final NotificationService notificationService;
    private final PaymentReminderEmailService emailService;

    @Value("${app.notifications.payment-reminders.zone:UTC}")
    private String timeZone;

    @Scheduled(
            cron = "${app.notifications.payment-reminders.cron:0 0 8 * * *}",
            zone = "${app.notifications.payment-reminders.zone:UTC}")
    public void sendDuePaymentReminders() {
        ZoneId zoneId = ZoneId.of(timeZone);
        LocalDate today = LocalDate.now(zoneId);
        for (LiabilityPaymentSchedule schedule : scheduleRepository.findActiveDueSchedules(today)) {
            try {
                if (paymentRepository.existsByPaymentScheduleIdAndPaymentDate(
                        schedule.getId(), schedule.getInstalmentDueDate())) {
                    continue;
                }

                var notificationId = notificationService.preparePaymentReminder(
                        schedule, RELATED_ENTITY_TYPE, zoneId);
                if (notificationId.isEmpty()) {
                    continue;
                }

                emailService.send(schedule, schedule.getInstalmentDueDate());
                notificationService.markPaymentReminderSent(notificationId.get());
            } catch (Exception exception) {
                log.error("Failed to send payment reminder for schedule {}", schedule.getId(), exception);
            }
        }
    }
}
